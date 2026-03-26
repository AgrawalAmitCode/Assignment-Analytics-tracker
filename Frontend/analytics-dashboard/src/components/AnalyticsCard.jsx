function AnalyticsCard({ heading, data }) {
  return (
    <div
      style={{
        border: "1px solid #ddd",
        fontFamily: "Arial",
        padding: "10px",
        borderRadius: "10px",
        marginBottom: "15px",
        width: "25%",
        boxShadow:'3px 5px whitesmoke',
        backgroundColor:'#F8F8FF',
        color: "#333" 
      }}
    >
      <h2>{heading}</h2>
      <h4>{data}</h4>
    </div>
  );
}

export default AnalyticsCard;
