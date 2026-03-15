import { Routes, Route } from 'react-router-dom'
import HomePage from './pages/home/HomePage'

function App() {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />

      {/* Auth */}
      {/* <Route path="/login" element={<LoginPage />} /> */}
      {/* <Route path="/signup" element={<SignupPage />} /> */}

      {/* Market */}
      {/* <Route path="/markets/:id" element={<MarketDetailPage />} /> */}

      {/* Product */}
      {/* <Route path="/products/:id" element={<ProductDetailPage />} /> */}

      {/* Open Sale */}
      {/* <Route path="/open-sales/:id" element={<OpenSalePage />} /> */}
      {/* <Route path="/open-sales/:id/queue" element={<QueueWaitingPage />} /> */}

      {/* Order */}
      {/* <Route path="/orders" element={<OrderListPage />} /> */}
      {/* <Route path="/orders/:id/checkout" element={<CheckoutPage />} /> */}

      {/* Influencer */}
      {/* <Route path="/my-shop" element={<MyShopPage />} /> */}
    </Routes>
  )
}

export default App
