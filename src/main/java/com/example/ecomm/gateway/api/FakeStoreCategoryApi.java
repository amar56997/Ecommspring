package com.example.ecomm.gateway.api;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter
public interface FakeStoreCategoryApi {

    @GetMapping("/product/category")
    callFakeStoreResponseDTO();


}
