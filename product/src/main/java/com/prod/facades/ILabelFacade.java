package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.LabelDTO;
import com.prod.models.products.Label;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


@Service
public interface ILabelFacade {
    ResponseObject<Label> createLabel(LabelDTO label);
    ResponseObject<Label> getLabel(LabelDTO label);
    ResponseObject<Page<Label>> getAllLabels(int page, int limit);
    ResponseObject<Page<Label>> getAllLabelsByName(String name, int page, int limit);
//    ResponseObject<Boolean> deleteLabel(LabelDTO label);
    ResponseObject<Label> updateLabel(LabelDTO label);
}
