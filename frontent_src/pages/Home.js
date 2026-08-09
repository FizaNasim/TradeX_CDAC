import { Link } from "react-router-dom";

import hero from "../assets/images/hero-bg.jpg";
import ipoBanner from "../assets/images/ipo-banner.jpg";
import newsBanner from "../assets/images/news-banner.jpg";
import chart from "../assets/images/stock-chart.png";

import "./Home.css";

function Home() {
  return (
    <>

      {/* HERO */}

      <section className="hero">

        <img src={hero} alt="" className="hero-img"/>

        <div className="hero-overlay">

          <h1>Trade Smart.</h1>

          <h1>Practice Without Risk.</h1>

          <p>
            Virtual Trading Platform with Live Market,
            IPO Investment & Portfolio Tracking.
          </p>

          <Link to="/register" className="btn btn-success btn-lg mt-3">
            Start Trading
          </Link>

        </div>

      </section>



      <div className="container mt-5">

        <div className="row">

          <div className="col-md-6 mb-4">

            <div className="feature-card">

              <img src={ipoBanner} alt="" />

              <div className="p-3">

                <h3>IPO Investment</h3>

                <p>
                  Apply upcoming IPOs using your virtual balance.
                </p>

                <Link
                  className="btn btn-success"
                  to="/ipo"
                >
                  Explore IPO
                </Link>

              </div>

            </div>

          </div>





          <div className="col-md-6 mb-4">

            <div className="feature-card">

              <img src={newsBanner} alt="" />

              <div className="p-3">

                <h3>Market News</h3>

                <p>
                  Follow business news and stock movements.
                </p>

                <Link
                  className="btn btn-primary"
                  to="/market"
                >
                  Explore Market
                </Link>

              </div>

            </div>

          </div>

        </div>

      </div>




      <div className="container mt-5 mb-5">

        <div className="row align-items-center">

          <div className="col-md-6">

            <img
              src={chart}
              className="img-fluid rounded shadow"
              alt=""
            />

          </div>

          <div className="col-md-6 text-white">

            <h2>Virtual Stock Trading</h2>

            <p className="mt-3">

              ✔ Buy Stocks

              <br/>

              ✔ Sell Stocks

              <br/>

              ✔ IPO Applications

              <br/>

              ✔ Portfolio Management

              <br/>

              ✔ Order History

              <br/>

              ✔ Profit & Loss Analysis

            </p>

          </div>

        </div>

      </div>

    </>
  );
}

export default Home;