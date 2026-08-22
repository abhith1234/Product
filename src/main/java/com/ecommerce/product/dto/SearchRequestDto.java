package com.ecommerce.product.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SearchRequestDto {
    private String query;
    private Integer pageSize;
    private Integer pageNumber;
    private List<SortParam> sortParams =  new ArrayList<>();
    private String category;
    private String brand;
}
