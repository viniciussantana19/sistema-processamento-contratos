package model.service;

public class PaypalService implements OnlinePaymentService {


    @Override
    public Double paymentFee(Double amount) {
        return amount + (0.02*amount);
    }

    @Override
    public Double interest(Double amount, Integer months) {
        double value = amount * (1+0.01*months);
        return paymentFee(value);
    }

}
