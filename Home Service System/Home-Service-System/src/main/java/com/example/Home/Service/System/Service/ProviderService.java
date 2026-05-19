package com.example.Home.Service.System.Service;

import com.example.Home.Service.System.Api.ApiException;
import com.example.Home.Service.System.Model.Category;
import com.example.Home.Service.System.Model.Provider;
import com.example.Home.Service.System.Repository.CategoryRepository;
import com.example.Home.Service.System.Repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderService {

    private final ProviderRepository providerRepository;
    private final CategoryRepository categoryRepository;
    private final ReviewService reviewService;

    public List<Provider> getProviders(){
        return providerRepository.findAll();
    }


    public void addProvider(Provider provider){

        Category category = categoryRepository.findCategoryById(provider.getCategoryId());

        if(category == null){
            throw new ApiException("Category not found");
        }
        providerRepository.save(provider);
    }

    public void updateProvider(Integer id , Provider provider){

        Provider oldProvider = providerRepository.findProviderById(id);

        if(oldProvider == null){
            throw new ApiException("No provider found for this id: " + id);
        }

        Category category = categoryRepository.findCategoryById(provider.getCategoryId());

        if(category == null){
            throw new ApiException("Category not found");
        }

        oldProvider.setName(provider.getName());
        oldProvider.setPhoneNumber(provider.getPhoneNumber());
        oldProvider.setCategoryId(provider.getCategoryId());
        oldProvider.setPricePerHour(provider.getPricePerHour());
        oldProvider.setIsAvailable(provider.getIsAvailable());

        providerRepository.save(oldProvider);
    }


    public void deleteProvider(Integer id){

        Provider provider = providerRepository.findProviderById(id);

        if(provider == null){
            throw new ApiException("No provider found for this id: " + id);
        }

        providerRepository.delete(provider);
    }


    public List<Provider> getAvailableProviderByCategoryId(Integer categoryId){

        Category category = categoryRepository.findCategoryById(categoryId);

        if(category == null){
            throw new ApiException("Category not found");
        }

        List<Provider> providers = providerRepository.getAvailableProviderByCategory(categoryId);

        if(providers.isEmpty()){
            throw new ApiException("No providers found");
        }

        return providers;
    }

    public List<Provider> filterProviderByPrice(String categoryName , double pricePerHour){

        if(pricePerHour <= 0){
            throw new ApiException("Price must be greater than 0");
        }

        Category category = categoryRepository.getCategoryByName(categoryName);

        if(category == null){
            throw new ApiException("Category not found");
        }

        List<Provider> providers = providerRepository.getProvidersByPrice(category.getId(),pricePerHour);

        if(providers.isEmpty()){
            throw new ApiException("No provider found");
        }

        return providers;
    }
    // Get providers of a specific service category
   // filtered by hourly price less than or equal to the given amount


    public List<Provider> sortProvidersByPriceAcs(String categoryName){

        Category category = categoryRepository.getCategoryByName(categoryName);

        if(category == null){
            throw new ApiException("Category not found");
        }

        List<Provider> providers = providerRepository.sortProvidersByPriceAsc(category.getId());

        return providers;

    }
    //Get a list of providers sorted by hourly price (lowest to highest)


    public Provider getTopRatedProvider(){

        List<Provider> providers = providerRepository.findAll();

        if(providers.isEmpty()){
            throw new ApiException("No providers found");
        }

        Provider topProvider = null;
        double highestRating = -1;
        for(Provider p : providers){

            double avgRating = reviewService.getProviderAverageRating(p.getId());

            if(avgRating > highestRating){
                highestRating = avgRating;
                topProvider = p;
            }
        }

        if(topProvider == null){
            throw new ApiException("No rated providers found");
        }

        return topProvider;
    }




}
