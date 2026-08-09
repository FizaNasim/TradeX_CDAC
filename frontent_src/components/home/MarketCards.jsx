import "./MarketCards.css";
import {
  FaChartLine,
  FaArrowTrendUp,
  FaArrowTrendDown,
  FaCoins
} from "react-icons/fa6";

function MarketCards() {

  const market = [
    {
      title: "NIFTY 50",
      value: "25,350",
      change: "+0.82%",
      icon: <FaChartLine />,
      green: true
    },
    {
      title: "SENSEX",
      value: "83,120",
      change: "+0.65%",
      icon: <FaArrowTrendUp />,
      green: true
    },
    {
      title: "BANK NIFTY",
      value: "57,450",
      change: "-0.31%",
      icon: <FaArrowTrendDown />,
      green: false
    },
    {
      title: "GOLD",
      value: "₹98,250",
      change: "+1.10%",
      icon: <FaCoins />,
      green: true
    }
  ];

  return (
    <div className="container my-5">

      <h2 className="text-white mb-4">
        Market Overview
      </h2>

      <div className="row">

        {market.map((item, index) => (

          <div className="col-lg-3 col-md-6 mb-4" key={index}>

            <div className="market-card">

              <div className="market-icon">
                {item.icon}
              </div>

              <h5>{item.title}</h5>

              <h3>{item.value}</h3>

              <p className={item.green ? "green" : "red"}>
                {item.change}
              </p>

            </div>

          </div>

        ))}

      </div>

    </div>
  );
}

export default MarketCards;