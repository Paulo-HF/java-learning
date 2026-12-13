package application;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<TaxPayer> list = new ArrayList<>();

        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println();
            System.out.println("Tax payer #" + i + " data:");

            char ch;
            do {
                System.out.print("Individual or company (i/c)? ");
                ch = sc.next().toLowerCase().charAt(0);

            } while (ch != 'i' && ch != 'c');

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Annual income: ");
            double annualIncome = sc.nextDouble();

            if (ch == 'i') {
                System.out.print("Health expenditures: ");
                double health = sc.nextDouble();

                Individual individual = new Individual(name, annualIncome, health);
                list.add(individual);
            } else {
                System.out.print("Number of employees: ");
                int employees = sc.nextInt();

                Company company = new Company(name, annualIncome, employees);
                list.add(company);
            }
        }

        double sum = 0.0;
        System.out.println();
        System.out.println("TAXES PAID:");
        for (TaxPayer tPayer : list) {
            double tax = tPayer.tax();
            System.out.println(tPayer.getName() + ": $ " + String.format("%.2f", tax));
            sum += tax;
        }
        System.out.println();
        System.out.println("TOTAL TAXES: $ " + String.format("%.2f", sum));

        sc.close();

    }
}