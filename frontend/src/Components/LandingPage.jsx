import React from "react";
import { Link } from "react-router-dom";

const LandingPage = () => {
  return (
    <div className="flex flex-col min-h-screen bg-gray-50 text-gray-800">
      {/* Header */}
      <header className="w-full bg-white shadow-md sticky top-0 z-50">
        <div className="container mx-auto px-6 py-4 flex justify-between items-center">
          <div className="text-2xl font-bold text-indigo-600">
            <Link to="/">XenoShop</Link>
          </div>
          <nav className="flex items-center space-x-6">
            <Link
              to="/dashboard"
              className="font-semibold text-gray-700 hover:text-indigo-600 transition-colors duration-300"
            >
              Dashboard
            </Link>
            <Link
              to="/login"
              className="font-semibold text-gray-700 hover:text-indigo-600 transition-colors duration-300"
            >
              Log In
            </Link>
            <Link
              to="/signup"
              className="bg-indigo-600 text-white font-semibold py-2 px-5 rounded-lg hover:bg-indigo-700 transition-colors duration-300"
            >
              Sign Up
            </Link>
          </nav>
        </div>
      </header>

      {/* Hero Section */}
      <main className="flex-grow">
        <section className="bg-white text-center py-28 px-5">
          <div className="max-w-4xl mx-auto">
            <h1 className="text-5xl md:text-6xl font-extrabold leading-tight mb-5">
              Seamless Shopify Integration
            </h1>
            <p className="text-lg text-gray-600 max-w-2xl mx-auto mb-10 leading-relaxed">
              Connect your store, ingest customer & order data, and get real-time insights.
            </p>
            <Link
              to="/signup"
              className="inline-block bg-indigo-600 text-white font-semibold py-4 px-9 text-lg rounded-lg hover:bg-indigo-700 hover:-translate-y-1 transition-all duration-300 ease-in-out shadow-lg hover:shadow-xl hover:shadow-indigo-500/40"
            >
              Get Started
            </Link>
          </div>
        </section>

        {/* Features Section */}
        <section className="py-24 px-5">
          <div className="container mx-auto max-w-6xl flex flex-col md:flex-row justify-center gap-10">
            <div className="bg-white p-10 rounded-lg shadow-lg text-center flex-1 max-w-sm hover:-translate-y-1.5 transition-transform duration-300 ease-in-out">
              <div className="text-5xl mb-5 text-indigo-600">🛒</div>
              <h3 className="text-2xl font-semibold mb-2.5">Multi-Tenant Support</h3>
              <p className="text-gray-600 leading-relaxed">
                Handle multiple Shopify stores with isolated data for each tenant.
              </p>
            </div>
            <div className="bg-white p-10 rounded-lg shadow-lg text-center flex-1 max-w-sm hover:-translate-y-1.5 transition-transform duration-300 ease-in-out">
              <div className="text-5xl mb-5 text-indigo-600">📊</div>
              <h3 className="text-2xl font-semibold mb-2.5">Real-Time Insights</h3>
              <p className="text-gray-600 leading-relaxed">
                Visualize orders, customers, and revenue trends directly on your dashboard.
              </p>
            </div>
            <div className="bg-white p-10 rounded-lg shadow-lg text-center flex-1 max-w-sm hover:-translate-y-1.5 transition-transform duration-300 ease-in-out">
              <div className="text-5xl mb-5 text-indigo-600">🔧</div>
              <h3 className="text-2xl font-semibold mb-2.5">Easy Setup</h3>
              <p className="text-gray-600 leading-relaxed">
                Quick Shopify store connection and API configuration with minimal effort.
              </p>
            </div>
          </div>
        </section>
      </main>

      {/* Footer */}
      <footer className="w-full bg-gray-800 text-gray-300 mt-auto">
        <div className="container mx-auto max-w-6xl py-8 px-6 flex flex-col md:flex-row justify-between items-center gap-5">
          <p>&copy; 2025 XenoShop. All rights reserved.</p>
          <div className="flex space-x-6">
            <a
              href="https://twitter.com"
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-indigo-400 transition-colors duration-300"
            >
              Twitter
            </a>
            <a
              href="https://facebook.com"
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-indigo-400 transition-colors duration-300"
            >
              Facebook
            </a>
            <a
              href="https://linkedin.com"
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-indigo-400 transition-colors duration-300"
            >
              LinkedIn
            </a>
          </div>
        </div>
      </footer>
    </div>
  );
};

export default LandingPage;
