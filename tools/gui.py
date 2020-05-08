import sys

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
  QHBoxLayout
)
from PySide2.QtGui import (
  QGuiApplication,
  QIcon
)
from PySide2.QtCore import Qt

length, width = 0, 0

class MainWindow(QWidget):
  
  def __init__(self):
    super().__init__()
    self.main_window_ui()
    self.show()
  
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

    # Создание виджетов
    self.main_layout = QGridLayout()
    self.down_layout = QHBoxLayout()
    self.right_layout = QVBoxLayout()
    self.setLayout(self.main_layout)
    self.dialog_call_button = QPushButton("Размер")
    self.water_button = QPushButton("Вода")
    self.road_button = QPushButton("Дорога")
    self.building_button = QPushButton("Здание")
    self.scrollArea = QScrollArea()
    self.scrollAreaWidgetContents = QWidget()

    # Действия кнопок
    self.dialog_call_button.clicked.connect(self.dialog_call)

    # Политика размеров
    sizePolicy = QSizePolicy(QSizePolicy.Fixed, QSizePolicy.Fixed)
    self.dialog_call_button.setSizePolicy(sizePolicy)
    self.water_button.setSizePolicy(sizePolicy)
    self.road_button.setSizePolicy(sizePolicy)
    self.building_button.setSizePolicy(sizePolicy)
    self.scrollAreaWidgetContents.setSizePolicy(sizePolicy)
    self.gridLayout = QGridLayout(self.scrollAreaWidgetContents)

    # Создание массива кнопок 
    self.buttons = []
    for i in range(width):
      self.buttons.append([])
      for j in range(length):
        self.buttons[i].append(QPushButton())

    # Добавление кнопок на форму
    for i in range(width):
      for j in range(length):
        self.gridLayout.addWidget(self.buttons[i][j], i, j)

    # Добавление виджетов в макет
    self.scrollArea.setWidget(self.scrollAreaWidgetContents)
    self.main_layout.addWidget(self.dialog_call_button)
    self.main_layout.addWidget(self.scrollArea, 0, 0)
    self.main_layout.addLayout(self.down_layout, 1, 0)
    self.main_layout.addLayout(self.right_layout, 0, 1)
    self.down_layout.addWidget(self.water_button)
    self.down_layout.addWidget(self.road_button)
    self.down_layout.addWidget(self.building_button)
    self.down_layout.addStretch()
    self.right_layout.addWidget(self.dialog_call_button)
    self.right_layout.addStretch()

  def dialog_call(self):
    self.ex_dialog = Dialog()
    # Показать окно диалога
    self.show()
    # Закрыть основное окно
    self.close()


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
    self.dialog_length = QLineEdit("20")
    self.dialog_width = QLineEdit("20")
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
    global length
    length = int(self.dialog_length.text())
    global width
    width = int(self.dialog_width.text())
    self.close()
    self.ex_main_window = MainWindow()


# Создание Qt приложения
app = QApplication(sys.argv)
# Создание и вызов диалогового окна
ex_dialog = Dialog()
# Запуск основного Qt цикла
sys.exit(app.exec_())

# TODO: Ограничения в поля ввода
# TODO: Отдельный модуль под импорты (опционально)