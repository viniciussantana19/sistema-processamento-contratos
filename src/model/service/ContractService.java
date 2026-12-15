package model.service;

import model.entities.Contract;
import model.entities.Installment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContractService {

    private OnlinePaymentService paymentService;

    public static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processContract(Contract contract, Integer months){
        Double pricePerInstallment = contract.getTotalValue()/months;
        for(int i = 1 ; i <= months ; i++){
            LocalDate futureInstallment = contract.getDate().plusMonths(i);
            contract.getInstallmentList().add(new Installment(futureInstallment,paymentService.interest(pricePerInstallment,i)));
        }
    }
}