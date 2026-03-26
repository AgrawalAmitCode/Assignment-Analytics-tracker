function TopPages({ data }) {
  return (
    <div
      style={{
        border: "1px solid #ddd",
        fontFamily:'Arial',
        padding: "15px",
        borderRadius: "10px",
        marginBottom: "15px",
        width: "25%",
        boxShadow:'3px 5px whitesmoke',
        backgroundColor:'#F8F8FF',
        color: "#333" 
      }}
    >
      <h2>Top Pages</h2>

      <ul>
        {data?.map((page, index) => (
          <li key={index}>{page}</li>
        ))}
      </ul>
    </div>
  );
}
export default TopPages;
