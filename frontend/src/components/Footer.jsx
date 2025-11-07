const Footer = () => {
  return (
    <footer className="bg-gray-800 text-white mt-auto">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
          <div>
            <h3 className="text-xl font-bold mb-4">🍽️ Akasa Food Ordering</h3>
            <p className="text-gray-400">
              Your favorite food, delivered fresh to your doorstep. Order now and enjoy delicious meals!
            </p>
          </div>
          <div>
            <h4 className="text-lg font-semibold mb-4">Quick Links</h4>
            <ul className="space-y-2 text-gray-400">
              <li>
                <a href="/" className="hover:text-white transition-colors">Home</a>
              </li>
              <li>
                <a href="/menu" className="hover:text-white transition-colors">Menu</a>
              </li>
              <li>
                <a href="/cart" className="hover:text-white transition-colors">Cart</a>
              </li>
            </ul>
          </div>
          <div>
            <h4 className="text-lg font-semibold mb-4">Contact</h4>
            <ul className="space-y-2 text-gray-400">
              <li>Email: support@akasa.com</li>
              <li>Phone: +1 (555) 123-4567</li>
              <li>Address: 123 Food Street, City</li>
            </ul>
          </div>
        </div>
        <div className="border-t border-gray-700 mt-8 pt-8 text-center text-gray-400">
          <p>&copy; 2024 Akasa Food Ordering. All rights reserved.</p>
        </div>
      </div>
    </footer>
  );
};

export default Footer;

