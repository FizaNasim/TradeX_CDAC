import "./StockTicker.css";

function StockTicker() {

  const stocks = [
    "RELIANCE ₹2,945 ▲ +2.3%",
    "TCS ₹4,120 ▲ +1.5%",
    "INFY ₹1,580 ▼ -0.8%",
    "HDFC BANK ₹1,960 ▲ +0.7%",
    "ICICI ₹1,280 ▲ +1.2%",
    "SBI ₹875 ▲ +2.1%",
    "ITC ₹490 ▼ -0.4%",
    "ADANI PORTS ₹1,420 ▲ +3.2%"
  ];

  return (
    <div className="ticker-wrapper">
      <div className="ticker-track">
        {[...stocks, ...stocks].map((stock, index) => (
          <span key={index} className="ticker-item">
            {stock}
          </span>
        ))}
      </div>
    </div>
  );
}

export default StockTicker;