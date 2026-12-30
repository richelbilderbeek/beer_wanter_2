PImage biertje = null;
int biertje_x = 0;
int biertje_y = 0;

PImage handje;
int handje_x = 0;
int handje_y = 0;
int handje_dx = 0;
int handje_dy = 0;

int z = 0;
boolean key_up_pressed = false;
boolean key_right_pressed = false;
boolean key_down_pressed = false;
boolean key_left_pressed = false;

int level = 0;

//Does the hand touch the beer?
boolean DoCollide()
{
  return handje_x < biertje_x + biertje.width
    && handje_x + handje.width > biertje_x
    && handje_y < biertje_y + biertje.height
    && handje_y + handje.height > biertje_y;
}

void setup() 
{
  fullScreen();
  biertje = loadImage("PicBeer.png");
  biertje_x = (width  / 2) - (biertje.width / 2);
  biertje_y = (height / 2) - (biertje.height / 2);
  handje = loadImage("PicHand.png");
  handje_x = (width  / 4) - (handje.width / 2);
  handje_y = (height / 4) - (handje.height / 2);
}

void draw() 
{
  if (key_up_pressed   ) { --handje_dy; }
  if (key_right_pressed) { ++handje_dx; }
  if (key_down_pressed ) { ++handje_dy; }
  if (key_left_pressed ) { --handje_dx; }
  handje_x += handje_dx;
  handje_y += handje_dy;
  
  ++z;
  background(255,255,z % 128);
  image(biertje,biertje_x,biertje_y);
  image(handje,handje_x,handje_y);
  
  textSize(24);
  fill(0);
  text("Beer gotten: " + level, 10, 30);

  biertje_x += floor(random(-level,level+1));
  biertje_y += floor(random(-level,level+1));
  if (biertje_x < 0) biertje_x = 0;
  else if (biertje_x + biertje.width > width) biertje_x = width - biertje.width;
  if (biertje_y < 0) biertje_y = 0;
  else if (biertje_y + biertje.height > height) biertje_y = height - biertje.height;
}

void keyReleased()
{
  if (key == CODED)
  {
    switch (keyCode)
    {
      case UP   : key_up_pressed    = false; return;
      case RIGHT: key_right_pressed = false; return;
      case DOWN : key_down_pressed  = false; return;
      case LEFT : key_left_pressed  = false; return;
    }
    return;
  }
  if (key == ' ')
  {
    if (DoCollide())
    {
      ++level;      
      biertje_x = (int)random(0,width - biertje.width);
      biertje_y = (int)random(0,height - biertje.height);
    }
  }
}

void keyPressed()
{
  if (key == CODED)
  {
    switch (keyCode)
    {
      case UP   : key_up_pressed    = true; return;
      case RIGHT: key_right_pressed = true; return;
      case DOWN : key_down_pressed  = true; return;
      case LEFT : key_left_pressed  = true; return;
    }
  }
}
