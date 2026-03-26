import { useEffect, useState } from "react";
import AnalyticsCard from "./AnalyticsCard";
import TopPages from "./TopPages";
import { fetchAnalytics } from "../service/AnalyticsTracker.service";
import Header from "./Header";

function AnalyticsTracker() {
  const [data, setData] = useState({});
  const [userId, setUserId] = useState("user1");
  const [top, setTop] = useState(5);


  const getAnalyticsData = async (userId, top) => {
    const responseData = await fetchAnalytics(userId, top);
    setData(responseData);
  };

  useEffect(() => {
    getAnalyticsData();
    const interval = setInterval(getAnalyticsData, 30000);

    return () => {
      clearInterval(interval);
    };
  }, []);

  const handleUserIdChange = (e) => {
    setUserId(e.target.value)
  }

  const handleTopPagesChange = (e) => {
    setTop(e.target.value)
  }

  const handleApply = () => {
    getAnalyticsData(userId, top);
  }

  return (
    <div style={{ textAlign:'center'}}>
      <Header title={"Welcome to Analytics Tracker"} />

          {/* Controls */}
      <div style={{ marginBottom: "20px", marginTop:'20px', fontFamily:'Arial' }}>
        <label>User: </label>
        <input
          value={userId}
          onChange={handleUserIdChange}
          style={{ marginRight: "20px" }}
        />

        <label>Top Pages: </label>
        <input
        style={{marginRight:'20px'}}
          type="number"
          value={top}
          onChange={handleTopPagesChange}
        />

        <button onClick={handleApply}>Apply</button>
      </div>

      <div
        style={{
          display: "flex",
          marginTop: "20px",
          flexDirection: "row",
          justifyContent: "space-evenly",
          width: "100%",
        }}
      >
        <AnalyticsCard heading={"Active Users"} data={data?.activeUsers} />
        <TopPages data={data?.topPages} />
        <AnalyticsCard heading={"User Sesssion"} data={data?.sessions} />
      </div>
    </div>
  );
}

export default AnalyticsTracker;
