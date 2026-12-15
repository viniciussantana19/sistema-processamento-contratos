package application;

import model.entities.Contract;
import model.entities.Installment;
import model.service.ContractService;
import model.service.PaypalService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Entre os dados do contrato:");
        System.out.println("Numero:");
        Integer contractNumber = sc.nextInt();
        System.out.println("Data (DD/MM/YYYY):");
        LocalDate date = LocalDate.parse(sc.next(), fmt);
        System.out.println("Valor do contrato:");
        Double contractValue = sc.nextDouble();
        System.out.println("Entre com o número de parcelas:");
        Integer installmentNumbers = sc.nextInt();

        Contract contracts = new Contract(contractNumber,date,contractValue);

        ContractService service = new ContractService(new PaypalService());

        service.processContract(contracts,installmentNumbers);

        System.out.println("Parcelas:");

        for (Installment installments : contracts.getInstallmentList()){
            System.out.println(installments);
        }

    }
}
