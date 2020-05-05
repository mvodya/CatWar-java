import sys

from PySide2.QtWidgets import (
  QApplication, QDialog, QLineEdit, QVBoxLayout, QPushButton, QWidget
)


class App(object):
  pass

class Dialog(QDialog):

  def __init__(self):
    super().__init__()
    self.dialog_ui()
    self.show()

  # Создание диалогового окна
  def dialog_ui(self):
    # Создание виджетов
    self.dialog_length = QLineEdit("1")
    self.dialog_width = QLineEdit("1")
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
    length = int(self.dialog_length.text())
    width = int(self.dialog_width.text())
    self.close()


# Создание Qt приложения
app = QApplication(sys.argv)
# Создание и вызова диалогового окна
ex_app = App()
ex_dialog = Dialog()
# Запуск основного Qt цикла
sys.exit(app.exec_())

# TODO: Ограничения в поля ввода