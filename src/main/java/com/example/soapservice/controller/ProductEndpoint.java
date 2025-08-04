package com.example.soapservice.controller;

import com.example.soapservice.model.Product;
import com.example.soapservice.repository.ProductRepository;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import products.GetProductRequest;
import products.GetProductResponse;
import products.GetAllProductsRequest;
import products.GetAllProductsResponse;

import static com.example.soapservice.repository.ProductRepository.products;

@Endpoint
public class ProductEndpoint {
    private static final String NAMESPACE_URI = "http://example.com/soapservice/model";

    private final ProductRepository productRepository;

    public ProductEndpoint(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getProductRequest")
    @ResponsePayload
    public GetProductResponse getProduct(@RequestPayload GetProductRequest request) {
        GetProductResponse response = new GetProductResponse();
        response.setProduct(productRepository.findProductById(request.getId()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllProductsRequest")
    @ResponsePayload
    public GetAllProductsResponse getAllProducts(@RequestPayload GetAllProductsRequest request) {
        GetAllProductsResponse response = new GetAllProductsResponse();
        response.getProducts().addAll(Arrays.asList(productRepository.findAllProducts()));
        return response;
    }
}