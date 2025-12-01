import "./App.css";
import AdGrid from "./features/ads/AdGrid";
import { useSelector } from "react-redux";

function App() {
  const isLoggedIn = useSelector((state) => state.auth?.isLoggedIn);

  return (
    <div className="App">
      <h1>Ad System</h1>
      <AdGrid />
    </div>
  );
}

export default App;
