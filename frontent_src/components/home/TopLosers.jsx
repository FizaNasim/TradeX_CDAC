import "./TopLosers.css";

function TopLosers() {

  const losers = [
    { name: "Infosys", price: "₹1,580", change: "-0.80%" },
    { name: "ITC", price: "₹490", change: "-0.40%" },
    { name: "Wipro", price: "₹310", change: "-1.20%" },
    { name: "HCL Tech", price: "₹1,620", change: "-0.95%" }
  ];

  return (

    <div className="container my-5">

      <h2 className="text-white mb-4">
        📉 Top Losers
      </h2>

      <div className="row">

        {losers.map((stock,index)=>(

          <div className="col-md-3 mb-4" key={index}>

            <div className="loser-card">

              <h5>{stock.name}</h5>

              <h3>{stock.price}</h3>

              <p>{stock.change}</p>

              <button className="btn btn-danger w-100">
                View
              </button>

            </div>

          </div>

        ))}

      </div>

    </div>

  );

}

export default TopLosers;