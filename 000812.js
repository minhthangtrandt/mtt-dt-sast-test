const bad = () => {
  for (i = 1; i < 5; i++) {
    Debug.write('loop index is ' + i)
    // {must_match}
    debugger;
  }
}