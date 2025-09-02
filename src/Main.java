public class Main {
    public static void main(String[] args) {
        Company company = new Company("ТехноПлюс", new taxes.IncomeMinusExpensesTaxSystem());

        Deal[] deals = {
                new Sale("Смартфон", 30000),
                new Sale("Чехол", 1000),
                new Expenditure("Зарядное устройство", 2000),
                new Expenditure("Наушники", 1500),
                new Sale("Планшет", 25000)
        };

        for (Deal deal : deals) {
            company.shiftMoney(deal.debitChange);
            company.shiftMoney(-deal.creditChange);
        }

        company.payTaxes();


        company.setTaxSystem(new taxes.IncomeTaxSystem());
        company.shiftMoney(50000); // доход
        company.shiftMoney(-10000); // расход
        company.payTaxes();


        Company company2 = new Company("Магазин Игр", new taxes.IncomeMinusExpensesTaxSystem());
        int result = company2.applyDeals(deals);
        System.out.println("Разница доходов и расходов до уплаты налогов: " + result + " руб.");
    }
}