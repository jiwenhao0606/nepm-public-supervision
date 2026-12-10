package com.neusoft.nepm.service;
import com.neusoft.nepm.po.AqiFeedback;
import com.neusoft.nepm.vo.ResponseData;
import java.util.List;
import java.util.Map;
public interface IAqiFeedbackService {
    ResponseData<List<AqiFeedback>> listAqiFeedbackByTelId(String telId);
    ResponseData<List<AqiFeedback>> listAqiFeedbackByGmId(Integer gmId);
    ResponseData<AqiFeedback> saveAqiFeedback(AqiFeedback feedback);
    ResponseData<AqiFeedback> getAqiFeedbackById(Integer afId);
    ResponseData<Integer> updateAqiFeedbackAssign(AqiFeedback feedback);
    ResponseData<Integer> updateAqiFeedbackState(AqiFeedback feedback);
    ResponseData<Map<String,Object>> listAqiFeedbackPage(Integer pageNum, Integer pageSize, AqiFeedback feedback);
}
