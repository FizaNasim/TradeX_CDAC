import "./IPOSection.css";

function IPOSection() {

  const ipos = [
    {
      company: "Tata Capital",
      price: "₹700 - ₹740",
      date: "Opens: 20 Aug 2026"
    },
    {
      company: "OYO",
      price: "₹310 - ₹330",
      date: "Opens: 28 Aug 2026"
    },
    {
      company: "Boat",
      price: "₹450 - ₹480",
      date: "Coming Soon"
    }
  ];

  return (

    <div className="container my-5">

      <h2 className="text-white mb-4">
        🚀 Trending IPOs
      </h2>

      <div className="row">

        {ipos.map((ipo,index)=>(

          <div className="col-md-4 mb-4" key={index}>

            <div className="ipo-card">

              <h4>{ipo.company}</h4>

              <p>{ipo.price}</p>

              <small>{ipo.date}</small>

              <button className="btn btn-success mt-3 w-100">
                Apply IPO
              </button>

            </div>

          </div>

        ))}

      </div>

    </div>

  );

}

export default IPOSection;