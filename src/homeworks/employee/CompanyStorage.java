package homeworks.employee;

public class CompanyStorage {
    private Company[] companies = new Company[10];
    private int size = 0;

    public void add(Company company) {
        if (getById(company.getCompanyId()) != null) {
            System.out.println("Company with ID " + company.getCompanyId() + " already exists.");
            return;
        }
        if (size == companies.length) {
            extend();
        }
        companies[size++] = company;
    }

    private void extend() {
        Company[] tmp = new Company[companies.length * 2];
        System.arraycopy(companies, 0, tmp, 0, companies.length);
        companies = tmp;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No companies yet.");
            return;
        }
        System.out.println("Companies:");
        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company getById(String id) {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }
        return null;
    }
}
