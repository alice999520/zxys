package com.zxys.pennant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zxys.common.utils.ErrorUtils;
import com.zxys.common.utils.QiNiuUtils;
import com.zxys.pennant.entity.Pennant;
import com.zxys.pennant.joint.constants.ErrorCodeConstants;
import com.zxys.pennant.joint.dto.*;
import com.zxys.pennant.joint.enums.OrderStatus;
import com.zxys.pennant.mapper.PennantMapper;
import com.zxys.pennant.service.PennantService;
import com.zxys.role.service.RoleService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 锦旗
 *
 * @author fuqiang
 * @date 2025/4/7
 */
@Service
public class PennantServiceImpl extends ServiceImpl<PennantMapper, Pennant> implements PennantService {
    @Resource
    private PennantMapper pennantMapper;

    @Resource
    private RoleService roleService;

    @Override
    public List<Pennant> selectList() {
        return pennantMapper.selectList(null);
    }

    @Override
    public IPage<Pennant> selectPage(Page<Pennant> page, Pennant pennant) {
        String orderId = pennant.getOrderId();
        Integer orderStatus = pennant.getOrderStatus();
        String salesman = pennant.getSalesman();
        String salesmanId = pennant.getSalesmanId();
        Date startOrderDate = pennant.getStartOrderDate();
        Date endOrderDate = pennant.getEndOrderDate();
        if (endOrderDate != null && startOrderDate != null && endOrderDate.before(startOrderDate)) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0009);
        }
        QueryWrapper<Pennant> query = new QueryWrapper<>();
        query.eq(ObjectUtils.isNotEmpty(orderId), "ORDER_ID", orderId);
        query.eq(ObjectUtils.isNotEmpty(orderStatus), "ORDER_STATUS", orderStatus);
        query.eq(ObjectUtils.isNotEmpty(salesman), "SALESMAN", salesman);
        query.eq(ObjectUtils.isNotEmpty(salesmanId), "SALESMAN_ID", salesmanId);
        query.ge(ObjectUtils.isNotEmpty(startOrderDate), "ORDER_DATE", startOrderDate);
        query.le(ObjectUtils.isNotEmpty(endOrderDate), "ORDER_DATE", endOrderDate);
        return pennantMapper.selectPage(page, query);
    }

    @Override
    public List<Pennant> getPennant(Pennant pennant) {
        QueryWrapper<Pennant> query = new QueryWrapper<>(pennant);
        return pennantMapper.selectList(query);
    }

    @Override
    public List<Pennant> getByOrderId(String orderId) {
        QueryWrapper<Pennant> query = new QueryWrapper<>();
        query.eq("ORDER_ID", orderId);
        return pennantMapper.selectList(query);
    }

    @Override
    public String delByOrderId(String orderId) {
        QueryWrapper<Pennant> query = new QueryWrapper<>();
        query.eq("ORDER_ID", orderId);
        List<Pennant> byOrderId = getByOrderId(orderId);
        if (ObjectUtils.isEmpty(byOrderId)) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0001);
        }
        pennantMapper.delete(query);
        for (Pennant pennant : byOrderId) {
            //删除七牛云图片
            QiNiuUtils.deleteFileFromQiNiu(pennant.getPicture());
        }
        return "删除成功";
    }

    @Override
    public List<Pennant> add(List<Pennant> pennant) {
        if (ObjectUtils.isEmpty(pennant)) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0004);
        }
        String orderId = pennant.get(0).getOrderId();
        Integer isRepeat = pennant.get(0).getIsRepeat();
        if (ObjectUtils.isEmpty(pennant)) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0005);
        }
        // isRepeat为1可重复,为2不能重复,订单状态为0已登记的订单里面
        switch (isRepeat) {
            case 1 -> pennantMapper.insert(pennant);
            case 2 -> {
                QueryWrapper<Pennant> query = new QueryWrapper<>();
                query.eq("ORDER_ID", orderId);
                query.eq("ORDER_STATUS", 0);
                List<Pennant> byOrderId = getByOrderId(orderId);
                if (ObjectUtils.isNotEmpty(byOrderId)) {
                    ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0002);
                }
            }
            default -> ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0008);
        }

        return pennant;
    }

    @Override
    public Pennant update(Pennant pennant) {
        QueryWrapper<Pennant> query = new QueryWrapper<>();
        query.eq("ID", pennant.getId());
        Pennant selectOne = pennantMapper.selectOne(query);
        if (ObjectUtils.isEmpty(selectOne)) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0006);
        }
        pennantMapper.updateById(pennant);
        return pennant;
    }

    @Override
    public Map<String, Object> allocation(AllocationDto dto) {
        //判断厂商
        //List<Role> roles = roleService.getRoleByUserId(dto.getFactory().toString());

        HashMap<String, Object> map = new HashMap<>(100);
        //目标修改的数据
        List<Pennant> pennants = pennantMapper.selectBatchIds(dto.getIds());
        //存在厂商
        List<Pennant> notExist = pennants.stream().filter(s -> s.getFactory() != null).toList();
        //不存在厂商
        List<Pennant> exist = pennants.stream().filter(s -> s.getFactory() == null).toList();
        for (Pennant pennant : exist) {
            pennant.setFactory(dto.getFactory());
            //orderStatus从0改成1
            pennant.setOrderStatus(OrderStatus.ORDERED.getCode());
        }
        this.updateBatchById(exist);
        map.put("success", exist);
        map.put("failed", notExist);
        return map;
    }

    @Override
    public Map<String, Object> allocationAll(AllocationAllDto dto) {
        pennantMapper.allocationAll(dto);
        return null;
    }

    @Override
    public void exportExcel(HttpServletRequest request, HttpServletResponse response, ExportExcelDto dto) throws IOException {
        // 获取用户选择的字段
        String[] selectedFields = dto.getSelectedFields();

        if (selectedFields == null || selectedFields.length == 0) {
            // 如果没有选择字段，返回错误信息
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0007);
            return;
        }

        // 将选择的字段传递给 MyBatis 查询
        List<String> fields = List.of(selectedFields);

        // 查询数据库
        List<Map<String, Object>> data = pennantMapper.getUsersByFields(dto.getSelectedFields(), dto.getQuery());

        // 生成 Excel 文件
        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Sheet1");

        // 创建表头
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < fields.size(); i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(fields.get(i));
        }

        // 填充数据
        for (int i = 0; i < data.size(); i++) {
            Row row = sheet.createRow(i + 1);
            Map<String, Object> rowData = data.get(i);
            for (int j = 0; j < selectedFields.length; j++) {
                String field = selectedFields[j];
                Object value = rowData.get(field);
                Cell cell = row.createCell(j);
                // 填充单元格数据，处理 null 值
                cell.setCellValue(value == null ? "" : String.valueOf(value));
            }
        }

        // 设置响应类型为 Excel 文件格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=\"456.xlsx\"");
        // 将 Excel 文件写入响应流
        try (ServletOutputStream out = response.getOutputStream()) {
            workbook.write(out);
        } finally {
            workbook.close();
        }
    }

    @Override
    public Map<String, Object> flowStatus(FlowStatusDto dto) {
        //判断订单状态
        if (!OrderStatus.existsByCode(dto.getStatus())) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0010);
        }
        //目标修改的数据
        List<Pennant> pennants = pennantMapper.selectBatchIds(dto.getIds());
        for (Pennant pennant : pennants) {
            pennant.setOrderStatus(dto.getStatus());
        }
        this.updateBatchById(pennants);
        return null;
    }

    @Override
    public Map<String, Object> flowStatusAll(FlowStatusAllDto dto) {
        //判断订单状态
        if (!OrderStatus.existsByCode(dto.getStatus())) {
            ErrorUtils.throwError(ErrorCodeConstants.PENNANT_0010);
        }
        pennantMapper.flowStatusAll(dto);
        return null;
    }
}
