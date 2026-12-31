package beverage;

public class Beverage {
    private String name;
    private int price;
    private String size;

    // 가격 계산
    public int calcPrice(){
        if(size.equals("T")){
            return price;
        } else if (size.equals("G")) {
            return price + 500;
        }else {
            return price + 1000;
        }

    }

    //최종 영수증 출력
    public void bill(){
        System.out.println("===================================");
        System.out.println("<주문하신 매뉴 영수증입니다>");
        System.out.println("매뉴명 : " + this.name);
        System.out.println("사이즈 : " + this.size);
        System.out.println("가격 : " + calcPrice() + "원");
    }

    // getter, setter
    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
