import React from "react";

const BlogCard = ({ blog, onReadMore }) => {
  return (
    <div className="bg-white p-4 mb-4 rounded-lg shadow-md">
      <h2 className="text-xl font-bold">{blog.title}</h2>
      <p className="text-gray-600 mt-1">By {blog.author}</p>
      <p className="mt-2 text-gray-800">
        {blog.content.length > 200
          ? blog.content.substring(0, 200) + "..."
          : blog.content}
      </p>
      <button
        onClick={() => onReadMore(blog.id)}
        className="mt-3 px-3 py-1 bg-blue-600 text-white rounded hover:bg-blue-700"
      >
        Read More
      </button>
    </div>
  );
};

export default BlogCard;
