@echo off
setlocal DisableDelayedExpansion
set "target=%~1"
if not defined target set "target=%~dp0src\main\resources\assets"

:: best double pass lossless png compression (as of 2026/12/25)
oxipng -o max -sr "%target%" && oxipng -o max -sr --zopfli "%target%"
