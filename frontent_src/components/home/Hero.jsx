import "./Hero.css";
import heroBg from "../../assets/images/hero-bg.jpg";
import { FaArrowTrendUp } from "react-icons/fa6";

function Hero() {
  return (
    <section
      className="hero"
      style={{ backgroundImage: `url(${heroBg})` }}
    >
      <div className="hero-overlay">

        <div className="hero-left">

          <span className="badge bg-success mb-3">
            Virtual Trading Platform
          </span>

          <h1>
            Learn Stock Market
            <br />
            Without Risk
          </h1>

          <p>
            Trade virtual stocks using ₹20,000 demo balance.
            Learn investing, IPOs and portfolio management
            without risking real money.
          </p>

          <div className="mt-4">

            <button className="btn btn-success btn-lg me-3">
              Start Trading
            </button>

            <button className="btn btn-outline-light btn-lg">
              Explore Market
            </button>

          </div>

        </div>

        <div className="hero-right">

          <div className="portfolio-card">

            <FaArrowTrendUp
              size={70}
              color="#27e36a"
            />

            <h2>₹20,000</h2>

            <p>Virtual Balance</p>

            <h5 className="text-success">
              +18.4%
            </h5>

          </div>

        </div>

      </div>
    </section>
  );
}

export default Hero;