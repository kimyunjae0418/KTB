package beverage;

public class Juice extends Beverage {
    private boolean addFruit = false;

    public Juice(String name, int price) {
        setName(name);
        setPrice(price);
    }

    public void setAddFruit(boolean addFruit) {
        this.addFruit = addFruit;
    }

    // 과일 추가에 따른 가격 상수 설정
    final int EXTRA_FRUIT = 1000;

    @Override
    public int calcPrice(){
        // 과일 추가했을 때
        if(addFruit){
            if(getSize().equals("t")){
                return this.getPrice() + EXTRA_FRUIT;
            } else if (getSize().equals("g")) {
                return this.getPrice() + 500 + EXTRA_FRUIT;
            } else {
                return this.getPrice() + 1000 + EXTRA_FRUIT;
            }
        }
        // 과일 추가 안했을 때
        if(getSize().equals("t")){
            return this.getPrice();
        } else if (getSize().equals("g")) {
            return this.getPrice() + 500;
        }
        return this.getPrice() + 1000;
    }

    //최종 영수증 출력
    @Override
    public void bill(){
        System.out.println("===================================");
        System.out.println("<주문하신 매뉴 영수증입니다>");
        System.out.println("매뉴명 : " + this.getName());
        System.out.println("사이즈 : " + this.getSize());
        System.out.println("가격 : " + calcPrice() + "원");
    }
}
