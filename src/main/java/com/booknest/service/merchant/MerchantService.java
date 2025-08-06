package com.booknest.service.merchant;

import com.booknest.dto.merchantDTO.MerchantRegistrationDTO;
import com.booknest.projection.MerchantLoginProjection;

public interface MerchantService {
		
	public void registerMerchant(MerchantRegistrationDTO dto) ;
	MerchantLoginProjection authenticateMerchant(String email, String password);

}
