// import logo from './logo.svg';
import './App.css';
import Welcome from "./components/Welcome/Welcome";
import LoginStyling from "./components/LoginStyling/LoginStyling";
import Login from "./components/Login/Login";
import Product from "./components/Product/Product"

function App() {
  return (
    <div className="App">
    <h2>HomePage</h2>
    <Welcome></Welcome>
    <LoginStyling></LoginStyling>
    <Login username="admin" password="whateverpassword"></Login>
    <Product></Product>
    </div>
  );
}

export default App;
