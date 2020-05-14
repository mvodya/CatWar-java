import sys
from functools import partial

from PySide2.QtWidgets import (
  QApplication,
  QDialog,
  QLineEdit,
  QVBoxLayout,
  QPushButton,
  QWidget,
  QScrollArea,
  QGridLayout,
  QGroupBox,
  QSizePolicy,
  QStyle,
  QHBoxLayout,
  QLabel
)
from PySide2.QtGui import (
  QGuiApplication,
  QIcon
)
from PySide2.QtCore import Qt

# Глобальные переменные
length, width = 0, 0
trigger = False
mapa = []

# CSS стили для кнопок в скролле
hole_style = u"QPushButton { background-color: #FFFFFF; }"
land_style = u"QPushButton { background-color: #228B22; }"
building_style = u"QPushButton { background-color: #808080; }"
water_style = u"QPushButton { background-color: #4682B4; }"
road_style = u"QPushButton { background-color: #000000; }"

# CSS стили для управляющих кнопок
hole_style_button = u"QPushButton { color: #FFFFFF; font-weight: bold; }"
land_style_button = u"QPushButton { color: #228B22; font-weight: bold; }"
building_style_button = u"QPushButton { color: #808080; font-weight: bold; }"
water_style_button = u"QPushButton { color: #4682B4; font-weight: bold; }"
road_style_button = u"QPushButton { color: #000000; font-weight: bold; }"

# Основное окно
class MainWindow(QWidget):

  def __init__(self):
    super().__init__()
    self.switch = 1
    if trigger is False:
      self.read_file()
    self.main_window_ui()
    self.show()

  # Чтение карты из файла
  def read_file(self):
    input_file = open("../core/assets/mapdata/mp_data.txt", "r")
    for i in input_file:
      mapa.append(i.split())
    global width, length
    width = len(mapa)
    length = len(mapa[0])

  # Интерфейс основного окна
  def main_window_ui(self):
    # Параметры основного окна
    self.setWindowTitle("Редактор карты")
    screen_size = QGuiApplication.primaryScreen().availableGeometry()
    self.setGeometry(
      QStyle.alignedRect(
        Qt.LeftToRight,
        Qt.AlignCenter,
        self.size(),
        QGuiApplication.primaryScreen().availableGeometry(),
      ),
    )
    self.resize(640, 480)
    icon_main_window = QIcon("icon_main_window.png")
    self.setWindowIcon(icon_main_window)

    ## Создание виджетов
    # Макеты
    self.main_layout = QGridLayout()
    self.down_layout = QHBoxLayout()
    self.right_layout = QVBoxLayout()
    self.setLayout(self.main_layout)
    # Кнопки
    self.dialog_call_button = QPushButton("Создать новую карту")
    self.save_button = QPushButton("Сохранить")
    self.hole_button = QPushButton("Пустота")
    self.hole_button.setStyleSheet(hole_style_button)
    self.land_button = QPushButton("Земля")
    self.land_button.setStyleSheet(land_style_button)
    self.water_button = QPushButton("Вода")
    self.water_button.setStyleSheet(water_style_button)
    self.road_button = QPushButton("Дорога")
    self.road_button.setStyleSheet(road_style_button)
    self.building_button = QPushButton("Здание")
    self.building_button.setStyleSheet(building_style_button)
    # Скролл
    self.scrollArea = QScrollArea()
    self.scrollAreaWidgetContents = QWidget()
    # Лейбл
    self.coord = QLabel("Coord: x: 0, y: 0")

    # Действия кнопок
    self.dialog_call_button.clicked.connect(self.dialog_call)
    self.save_button.clicked.connect(self.save)
    self.hole_button.clicked.connect(self.put_the_hole)
    self.land_button.clicked.connect(self.put_the_land)
    self.building_button.clicked.connect(self.put_the_building)
    self.water_button.clicked.connect(self.put_the_water)
    self.road_button.clicked.connect(self.put_the_road)
    # Политика размеров
    sizePolicy = QSizePolicy(QSizePolicy.Fixed, QSizePolicy.Fixed)
    self.dialog_call_button.setSizePolicy(sizePolicy)
    self.hole_button.setSizePolicy(sizePolicy)
    self.land_button.setSizePolicy(sizePolicy)
    self.building_button.setSizePolicy(sizePolicy)
    self.water_button.setSizePolicy(sizePolicy)
    self.road_button.setSizePolicy(sizePolicy)
    self.scrollAreaWidgetContents.setSizePolicy(sizePolicy)
    self.gridLayout = QGridLayout(self.scrollAreaWidgetContents)
    self.gridLayout.setSpacing(0)
    # Создание массива кнопок 
    self.buttons = []
    for i in range(width):
      self.buttons.append([])
      for j in range(length):
        self.buttons[i].append(QPushButton())
        if int(mapa[i][j]) == 0:
          self.buttons[i][j].setStyleSheet(hole_style)
        elif int(mapa[i][j]) == 1:
          self.buttons[i][j].setStyleSheet(land_style)
        elif int(mapa[i][j]) == 2:
          self.buttons[i][j].setStyleSheet(building_style)
        elif int(mapa[i][j]) == 4:
          self.buttons[i][j].setStyleSheet(water_style)
        elif int(mapa[i][j]) == 5:
          self.buttons[i][j].setStyleSheet(road_style)
        self.buttons[i][j].clicked.connect(partial(self.set_label, i, j))
    # Добавление кнопок на форму
    for i in range(width):
      for j in range(length):
        self.gridLayout.addWidget(self.buttons[i][j], i, j)

    ## Добавление виджетов в макет
    # Скролл
    self.scrollArea.setWidget(self.scrollAreaWidgetContents)
    # Основной макет
    self.main_layout.addWidget(self.dialog_call_button)
    self.main_layout.addWidget(self.scrollArea, 0, 0)
    self.main_layout.addLayout(self.down_layout, 1, 0)
    self.main_layout.addLayout(self.right_layout, 0, 1)
    # Нижний макет
    self.down_layout.addWidget(self.hole_button)
    self.down_layout.addWidget(self.land_button)
    self.down_layout.addWidget(self.building_button)
    self.down_layout.addWidget(self.water_button)
    self.down_layout.addWidget(self.road_button)
    self.down_layout.addStretch()
    # Правый макет
    self.right_layout.addWidget(self.dialog_call_button)
    self.right_layout.addWidget(self.save_button)
    self.right_layout.addWidget(self.coord)
    self.right_layout.addStretch()

  # Вызов диалогового окна
  def dialog_call(self):
    self.ex_dialog = Dialog()
    # Показать окно диалога
    self.show()
    # Закрыть основное окно
    self.close()

  # Сохранение карты в файл
  def save(self):
    output_file = open("../core/assets/mapdata/mp_data.txt", "w")
    for i in range(width):
      for j in range(length):
        output_file.write(str(mapa[i][j]) + " ")
        if j == width - 1:
          output_file.write("\n")

  # Поставить пустоту
  def put_the_hole(self):
    self.switch = 0

  # Поставить землю
  def put_the_land(self):
    self.switch = 1

  # Поставить здание
  def put_the_building(self):
    self.switch = 2

  # Поставить воду
  def put_the_water(self):
    self.switch = 4

  # Поставить дорогу
  def put_the_road(self):
    self.switch = 5

  # Покраска кнопки в скролле
  def set_label(self, i, j):
    self.coord.setText(f"Coord: x: {j}, y: {i}")
    if self.switch == 0:
      self.buttons[i][j].setStyleSheet(hole_style)
    elif self.switch == 1:
      self.buttons[i][j].setStyleSheet(land_style)
    elif self.switch == 2:
      self.buttons[i][j].setStyleSheet(building_style)
    elif self.switch == 4:
      self.buttons[i][j].setStyleSheet(water_style)
    elif self.switch == 5:
      self.buttons[i][j].setStyleSheet(road_style)
    mapa[i][j] = self.switch


# Диалоговое окно
class Dialog(QDialog):

  def __init__(self):
    super().__init__()
    self.dialog_ui()
    self.show()

  # Создание диалогового окна
  def dialog_ui(self):
    # Параметры диалогового окна
    icon_dialog = QIcon("icon_dialog.png")
    self.setWindowIcon(icon_dialog)
    self.setWindowTitle("Размер карты")
    # Создание виджетов
    self.dialog_length = QLineEdit("50")
    self.dialog_width = QLineEdit("50")
    self.dialog_button = QPushButton("Задать")
    # Создание макета и добавление виджетов
    layout = QVBoxLayout()
    layout.addWidget(self.dialog_length)
    layout.addWidget(self.dialog_width)
    layout.addWidget(self.dialog_button)
    # Установка макета диалога
    self.setLayout(layout)
    # Добавление сигнала кнопки
    self.dialog_button.clicked.connect(self.set_field_size)

  # Получение значений длины и ширины
  def set_field_size(self):
    global length, width
    length = int(self.dialog_length.text())
    width = int(self.dialog_width.text())
    global trigger, mapa
    trigger = True
    mapa = []
    for i in range(width):
      mapa.append([])
      for j in range(length):
        mapa[i].append(1)
    self.close()
    self.ex_main_window = MainWindow()


# Создание Qt приложения
app = QApplication(sys.argv)
# Создание и вызов диалогового окна
ex_main_window = MainWindow()
# Запуск основного Qt цикла
sys.exit(app.exec_())
