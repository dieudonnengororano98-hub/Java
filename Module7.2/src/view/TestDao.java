package view;

import dao.CurrencyDao;

public class TestDao {
    public static void main(String[] args) {
        CurrencyDao dao = new CurrencyDao();
        try {
            System.out.println(dao.getExchangeRate("USD"));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}