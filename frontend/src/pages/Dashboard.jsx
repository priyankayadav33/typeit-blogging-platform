import React from "react";
import { Link } from "react-router-dom";

const Dashboard = () => {
  return (
    <div className="max-w-7xl mx-auto p-6">
      <h1 className="text-3xl font-bold mb-6">Welcome to Your Dashboard</h1>
      <p className="mb-4">Here you can manage your blogs and account.</p>

      <div className="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
        <Link
          to="/create-blog"
          className="bg-blue-600 text-white p-4 rounded-lg hover:bg-blue-700 text-center"
        >
          Create New Blog
        </Link>

        <Link
          to="/blogs"
          className="bg-green-600 text-white p-4 rounded-lg hover:bg-green-700 text-center"
        >
          View All Blogs
        </Link>

        <Link
          to="/profile"
          className="bg-yellow-500 text-white p-4 rounded-lg hover:bg-yellow-600 text-center"
        >
          Manage Profile
        </Link>
      </div>
    </div>
  );
};

export default Dashboard;
