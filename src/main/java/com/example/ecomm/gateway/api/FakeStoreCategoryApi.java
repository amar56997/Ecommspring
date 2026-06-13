package com.example.ecomm.gateway.api;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public interface FakeStoreCategoryApi {

    @GET("/product/category")
    callFakeStoreResponseDTO();


}
