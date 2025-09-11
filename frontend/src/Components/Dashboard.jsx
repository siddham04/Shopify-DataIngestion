import React, { useEffect, useState } from "react";
import axios from "axios";
import {
  Chart as ChartJS,
  Title,
  Tooltip,
  Legend,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
} from "chart.js";
import { Line, Bar } from "react-chartjs-2";

ChartJS.register(
  Title,
  Tooltip,
  Legend,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement
);

const Dashboard = () => {
  const [stats, setStats] = useState({
    totalOrders: 0,
    totalCustomers: 0,
    totalRevenue: 0,
    topCustomers: [],
    recentOrders: [],
    ordersByDate: {},
  });

  useEffect(() => {
    const fetchData = async () => {
      try {
        const ordersRes = await axios.get("/api/orders");
        const customersRes = await axios.get("/api/customers");

        const orders = ordersRes.data;
        const customers = customersRes.data;

        // Aggregate stats
        const totalOrders = orders.length;
        const totalCustomers = customers.length;
        const totalRevenue = orders.reduce((sum, o) => sum + o.totalAmount, 0);

        const topCustomers = customers
          .sort((a, b) => b.totalSpent - a.totalSpent)
          .slice(0, 5);

        // Group orders by date
        const ordersByDate = {};
        orders.forEach((order) => {
          const date = new Date(order.date).toLocaleDateString();
          ordersByDate[date] = (ordersByDate[date] || 0) + 1;
        });

        setStats({
          totalOrders,
          totalCustomers,
          totalRevenue,
          topCustomers,
          recentOrders: orders.slice(-5).reverse(),
          ordersByDate,
        });
      } catch (err) {
        console.error("Error fetching dashboard data:", err);
      }
    };

    fetchData();
  }, []);

  // Prepare Chart Data
  const orderDates = Object.keys(stats.ordersByDate);
  const orderCounts = Object.values(stats.ordersByDate);

  const ordersChartData = {
    labels: orderDates,
    datasets: [
      {
        label: "Orders",
        data: orderCounts,
        borderColor: "rgba(79, 70, 229, 1)",
        backgroundColor: "rgba(79, 70, 229, 0.3)",
        fill: true,
        tension: 0.4,
      },
    ],
  };

  const revenueChartData = {
    labels: orderDates,
    datasets: [
      {
        label: "Revenue",
        data: orderCounts.map((count) => count * 50), // Dummy revenue mapping
        backgroundColor: "rgba(79, 70, 229, 0.7)",
      },
    ],
  };

  return (
    <div className="min-h-screen bg-gray-50 p-6">
      <h1 className="text-3xl font-bold text-indigo-600 mb-8">Dashboard</h1>

      {/* Metric Cards */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-10">
        <div className="bg-white shadow-lg rounded-lg p-6 flex flex-col items-center hover:scale-105 transform transition">
          <div className="text-indigo-600 text-4xl mb-3">🛒</div>
          <h2 className="text-xl font-semibold mb-2">Total Orders</h2>
          <p className="text-gray-700 text-2xl">{stats.totalOrders}</p>
        </div>
        <div className="bg-white shadow-lg rounded-lg p-6 flex flex-col items-center hover:scale-105 transform transition">
          <div className="text-indigo-600 text-4xl mb-3">👥</div>
          <h2 className="text-xl font-semibold mb-2">Customers</h2>
          <p className="text-gray-700 text-2xl">{stats.totalCustomers}</p>
        </div>
        <div className="bg-white shadow-lg rounded-lg p-6 flex flex-col items-center hover:scale-105 transform transition">
          <div className="text-indigo-600 text-4xl mb-3">💰</div>
          <h2 className="text-xl font-semibold mb-2">Revenue</h2>
          <p className="text-gray-700 text-2xl">${stats.totalRevenue}</p>
        </div>
      </div>

      {/* Charts Section */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-10">
        <div className="bg-white shadow-lg rounded-lg p-6">
          <h2 className="text-2xl font-semibold text-indigo-600 mb-4">
            Orders Over Time
          </h2>
          {orderDates.length > 0 ? (
            <Line data={ordersChartData} />
          ) : (
            <p className="text-gray-500">No order data available</p>
          )}
        </div>
        <div className="bg-white shadow-lg rounded-lg p-6">
          <h2 className="text-2xl font-semibold text-indigo-600 mb-4">
            Revenue Trend
          </h2>
          {orderDates.length > 0 ? (
            <Bar data={revenueChartData} />
          ) : (
            <p className="text-gray-500">No revenue data available</p>
          )}
        </div>
      </div>

      {/* Top Customers Table */}
      <div className="bg-white shadow-lg rounded-lg p-6 mb-10">
        <h2 className="text-2xl font-semibold text-indigo-600 mb-4">
          Top Customers
        </h2>
        <table className="w-full table-auto border-collapse">
          <thead>
            <tr className="bg-indigo-100">
              <th className="px-4 py-2 text-left">Name</th>
              <th className="px-4 py-2 text-left">Email</th>
              <th className="px-4 py-2 text-left">Total Spent</th>
            </tr>
          </thead>
          <tbody>
            {stats.topCustomers.length > 0 ? (
              stats.topCustomers.map((c, i) => (
                <tr
                  key={i}
                  className="border-b hover:bg-indigo-50 transition"
                >
                  <td className="px-4 py-2">{c.name}</td>
                  <td className="px-4 py-2">{c.email}</td>
                  <td className="px-4 py-2">${c.totalSpent}</td>
                </tr>
              ))
            ) : (
              <tr>
                <td
                  colSpan="3"
                  className="px-4 py-2 text-center text-gray-500"
                >
                  No customer data available
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      {/* Recent Orders */}
      <div className="bg-white shadow-lg rounded-lg p-6">
        <h2 className="text-2xl font-semibold text-indigo-600 mb-4">
          Recent Orders
        </h2>
        {stats.recentOrders.length > 0 ? (
          <ul className="space-y-3">
            {stats.recentOrders.map((order) => (
              <li
                key={order.id}
                className="border rounded-lg p-4 flex justify-between items-center hover:shadow-md transition"
              >
                <span>
                  Order #{order.id} by {order.customerName}
                </span>
                <span className="font-semibold">${order.totalAmount}</span>
              </li>
            ))}
          </ul>
        ) : (
          <p className="text-gray-500">No recent orders</p>
        )}
      </div>
    </div>
  );
};

export default Dashboard;
