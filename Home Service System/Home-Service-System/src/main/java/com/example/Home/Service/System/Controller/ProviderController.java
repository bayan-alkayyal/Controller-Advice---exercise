package com.example.Home.Service.System.Controller;

import com.example.Home.Service.System.Api.ApiResponse;
import com.example.Home.Service.System.Model.Provider;
import com.example.Home.Service.System.Service.ProviderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/provider")
@RequiredArgsConstructor
public class ProviderController {

    private final ProviderService providerService;

    @GetMapping("/get")
    public ResponseEntity<?> getProviders() {

        return ResponseEntity.status(200).body(providerService.getProviders());

    }

    @PostMapping("/add")
    public ResponseEntity<?> addProvider(@RequestBody @Valid Provider provider) {

        providerService.addProvider(provider);
        return ResponseEntity.status(200).body(new ApiResponse("Provider added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProvider(@PathVariable Integer id, @RequestBody @Valid Provider provider) {

        providerService.updateProvider(id, provider);
        return ResponseEntity.status(200).body(new ApiResponse("Provider updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProvider(@PathVariable Integer id) {

        providerService.deleteProvider(id);
        return ResponseEntity.status(200).body(new ApiResponse("Provider deleted successfully"));
    }

    @GetMapping("/get-by-category/{categoryId}")
    public ResponseEntity<?> getAvailableProviderByCategoryId(@PathVariable Integer categoryId){

        List<Provider> provider = providerService.getAvailableProviderByCategoryId(categoryId);
        return ResponseEntity.status(200).body(provider);
    }

    @GetMapping("/filter-by-price/{categoryName}/{pricePerHour}")
    public ResponseEntity<?> filterProviderByPrice(@PathVariable String categoryName , @PathVariable double pricePerHour){

        List<Provider> providers = providerService.filterProviderByPrice(categoryName,pricePerHour);
        return ResponseEntity.status(200).body(providers);
    }

    @GetMapping("/sort-price/{categoryName}")
    public ResponseEntity<List<Provider>> sortProvidersByPriceAsc(@PathVariable String categoryName){

        List<Provider> providers = providerService.sortProvidersByPriceAcs(categoryName);
        return ResponseEntity.status(200).body(providers);
    }

    @GetMapping("/top-rated")
    public ResponseEntity<?> getTopRatedProvider(){

        Provider provider = providerService.getTopRatedProvider();
        return ResponseEntity.status(200).body(provider);
    }
}
