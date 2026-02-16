const {app, BrowserWindow} = require('electron');

let mainWindow;

function createWindow() {
  mainWindow = new BrowserWindow({
    width: 1200,
    height: 800,
    title: 'Productivity Manager',
    webPreferences: {
      contextIsolation: true
    }
  });

  mainWindow.loadURL('http://localhost:4200');

  mainWindow.on('closed', () => {
    mainWindow = null;
  })
}

app.whenReady().then(createWindow);

app.on('window-all-closed', () => {
  if (process.platform != 'darwin') {
    app.quit();
  }
});

app.on('activate', () => {
  if (BrowserWindow.getAllWindows().length === 0) {
    createWindow();
  }
});
