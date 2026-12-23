// import logo from './logo.svg';
import './App.css';
import Home from "./components/Home/Home";
import Product from "./components/Product/Product";
import NewProduct from "./components/NewProduct/NewProduct";
import {BrowserRouter, Routes, Route, Link } from 'react-router-dom';
import App1 from '../../hello-app/src/components/LiftingState/App1';

function App() {
  return (
    <BrowserRouter>
      <nav>
        <Link to="/">Home</Link> |
        <Link to="/products">Product List</Link> | 
        <Link to="/newproduct">New Product</Link>
        <Routes>
          <Route path="/" element={<Home />}></Route>
          <Route path="/products" element={<Product />}></Route>
          <Route path="/newproduct" element={<NewProduct/>}></Route>
        </Routes>
      </nav>
    </BrowserRouter>
  );
}

//1. Install react-router-dom
//2. Add router imports
//3. Wrap in browser router
//4. Set up routes

export default App;
