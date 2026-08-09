import "./TopGainers.css";

function TopGainers() {

  const gainers = [
    { name: "Reliance", price: "₹2,945", change: "+2.30%" },
    { name: "TCS", price: "₹4,120", change: "+1.50%" },
    { name: "SBI", price: "₹875", change: "+2.10%" },
    { name: "Adani Ports", price: "₹1,420", change: "+3.20%" }
  ];

  return (
    <div className="container my-5">
      <h2 className="text-white mb-4">🔥 Top Gainers</h2>

      <div className="row">
        {gainers.map((stock, index) => (
          <div className="col-md-3 mb-4" key={index}>
            <div className="gainer-card">
              <h5>{stock.name}</h5>
              <h3>{stock.price}</h3>
              <p>{stock.change}</p>
              <button className="btn btn-success w-100">
                Buy
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}

export default TopGainers;