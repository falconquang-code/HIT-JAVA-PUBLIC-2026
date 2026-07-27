package abc;
    public class SinhVien {
        private String name;
        private double diem;
//    public SinhVien(){
//        name="noname";
//        diem=8.5;
//    }

        public SinhVien() {
            name="Quang";
            diem=3.6;
        }
        public SinhVien(String name, double diem) {
            this.name = name;
            this.diem= diem;
        }
        public void hienThitt (){
            System.out.println(name +" "+diem);
        }
        public String getRank(){
            return diem>=8 ? "gioi" : diem>=5 ? "kha" :  "tbinh" ;
        }
        public double diemT(){
            return diem;
        }
    }

