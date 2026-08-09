import "./NewsSection.css";

function NewsSection() {

  const news = [

    {
      title:"Sensex closes higher amid banking rally",
      source:"Economic Times"
    },

    {
      title:"Reliance announces new green energy investment",
      source:"Moneycontrol"
    },

    {
      title:"Nifty hits fresh all-time high",
      source:"Business Standard"
    }

  ];

  return (

    <div className="container my-5">

      <h2 className="text-white mb-4">
        📰 Market News
      </h2>

      <div className="row">

        {news.map((item,index)=>(

          <div className="col-md-4 mb-4" key={index}>

            <div className="news-card">

              <h5>{item.title}</h5>

              <small>{item.source}</small>

            </div>

          </div>

        ))}

      </div>

    </div>

  );

}

export default NewsSection;