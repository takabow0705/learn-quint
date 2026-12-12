module counter {
  var count: int

  action init = count' = 0

  action increment = all {
    count < 3,
    count' = count + 1,
  }

  action reset = count' = 0

  action step = any {
    increment,
    reset,
  }

  val bounded = count >= 0 and count <= 3
}
