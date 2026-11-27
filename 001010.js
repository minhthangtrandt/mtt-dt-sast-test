const express = require('express');

const app = express();
const PORT = 3000;

app.listen(PORT, ()=>{
  console.log("app running on port "+PORT);
})

app.get("/user", (req, res)=>{
  var name = req.query.name;
  // {must_match}
  buff = Buffer.from(name)
  res.status = 200
})