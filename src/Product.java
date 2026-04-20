public class Product {
        private int id;
        private String emer;
        private Category category;
        private double cmim;

        public Product(int id, String emer, Category category, double cmim) {
                this.id = id;
                this.emer = emer;
                this.category = category;
                this.cmim = cmim;
        }
        public int getId() {
                return id;
        }
        public String getEmer() {
                return emer;
        }
        public Category getCategory() {
                return category;
        }
        public double getCmim() {
                return cmim;
        }
}
