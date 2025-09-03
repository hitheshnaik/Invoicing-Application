package in.hithesh.billingsoftware.service;

import com.razorpay.RazorpayException;
import in.hithesh.billingsoftware.io.RazorpayOrderResponse;

public interface RazorpayService {

    RazorpayOrderResponse createOrder(Double amount, String currency)throws RazorpayException;

}
