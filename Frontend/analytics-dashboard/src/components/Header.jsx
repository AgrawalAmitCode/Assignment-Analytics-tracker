function Header({ title }) {
  return (
    <div style={{ textAlign: "center", fontFamily:'Arial',padding:'10px',  background:'#FAEBD7', color: "#333" }}>
      <h1>{title}</h1>
      {/* <hr /> */}
    </div>
  );
}

export default Header;
