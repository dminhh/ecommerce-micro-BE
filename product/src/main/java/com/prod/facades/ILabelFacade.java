package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.LabelDTO;
import com.prod.models.products.Label;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ILabelFacade {
    ResponseObject<Label> createLabel(LabelDTO label);
    ResponseObject<Label> getLabel(LabelDTO label);
    ResponseObject<List<Label>> getAllLabels();
    ResponseObject<List<Label>> getAllLabelsByName(String name);
    ResponseObject<Boolean> deleteLabel(LabelDTO label);
    ResponseObject<Label> updateLabel(LabelDTO label);
}
