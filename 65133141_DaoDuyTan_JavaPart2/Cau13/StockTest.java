package Cau13;
class Stock {
    private String symbol;
    private String name;
    private double previousClosingPrice;
    private double currentPrice;

    public Stock() {
        this.symbol = "";
        this.name = "";
        this.previousClosingPrice = 0.0;
        this.currentPrice = 0.0;
    }

    public Stock(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPreviousClosingPrice() {
        return previousClosingPrice;
    }

    public void setPreviousClosingPrice(double price) {
        this.previousClosingPrice = price;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double price) {
        this.currentPrice = price;
    }

    public double changePercent() {
        if (previousClosingPrice == 0) {
            return 0;
        }
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }
}

public class StockTest {
    public static void main(String[] args) {
        Stock stock = new Stock("SUNW", "Sun Microsystems Inc");
        stock.setPreviousClosingPrice(100);
        stock.setCurrentPrice(90);

        System.out.println("Stock: " + stock.getSymbol() + " - " + stock.getName());
        System.out.println("Previous Closing Price: " + stock.getPreviousClosingPrice());
        System.out.println("Current Price: " + stock.getCurrentPrice());
        System.out.println("Price Change Percentage: " + stock.changePercent() + "%");
    }
}
