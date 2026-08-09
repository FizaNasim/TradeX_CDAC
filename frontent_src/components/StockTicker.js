import "../styles/home.css";

function StockTicker() {

  const stocks = [
    "RELIANCE ₹2945 ▲ +2.3%",
    "TCS ₹4120 ▲ +1.5%",
    "INFY ₹1580 ▼ -0.8%",
    "HDFC ₹1960 ▲ +0.7%",
    "SBI ₹875 ▲ +1.2%",
    "ITC ₹490 ▼ -0.4%",
    "ADANI ₹2580 ▲ +3.5%"
  ];

  return (
    <div className="ticker-container">
      <div className="ticker">
        {stocks.concat(stocks).map((stock, index) => (
          <span key={index}>{stock}</span>
        ))}
      </div>
    </div>
  );
}

export default StockTicker;