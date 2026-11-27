package com.example.tetrsi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webViewTabla;

    private static final String TABLA_HTML =
            "<!DOCTYPE html>\n" +
                    "<html lang=\"mk\">\n" +
                    "<head>\n" +
                    "<meta charset=\"UTF-8\">\n" +
                    "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no\">\n" +
                    "<meta name=\"apple-mobile-web-app-capable\" content=\"yes\">\n" +
                    "<meta name=\"apple-mobile-web-app-status-bar-style\" content=\"black-translucent\">\n" +
                    "<meta name=\"apple-mobile-web-app-title\" content=\"TABLA\">\n" +
                    "<title>TABLA</title>\n" +
                    "<link id=\"appleIcon\" rel=\"apple-touch-icon\" href=\"\">\n" +
                    "<link id=\"favIcon\" rel=\"icon\" type=\"image/png\" href=\"\">\n" +
                    "<script>\n" +
                    "(function() {\n" +
                    "  const c = document.createElement(\"canvas\");\n" +
                    "  c.width = 512;\n" +
                    "  c.height = 512;\n" +
                    "  const ctx = c.getContext(\"2d\");\n" +
                    "  const grad = ctx.createRadialGradient(256, 256, 40, 256, 256, 360);\n" +
                    "  grad.addColorStop(0, \"#115E38\");\n" +
                    "  grad.addColorStop(1, \"#062B19\");\n" +
                    "  ctx.fillStyle = grad;\n" +
                    "  ctx.fillRect(0, 0, 512, 512);\n" +
                    "  const goldGrad = ctx.createLinearGradient(0, 195, 0, 315);\n" +
                    "  goldGrad.addColorStop(0, \"#FFF0A6\");\n" +
                    "  goldGrad.addColorStop(0.5, \"#E0B24B\");\n" +
                    "  goldGrad.addColorStop(1, \"#9E721E\");\n" +
                    "  ctx.font = \"bold 104px Georgia, serif\";\n" +
                    "  ctx.textAlign = \"center\";\n" +
                    "  ctx.textBaseline = \"middle\";\n" +
                    "  ctx.shadowColor = \"rgba(0, 0, 0, 0.55)\";\n" +
                    "  ctx.shadowBlur = 14;\n" +
                    "  ctx.shadowOffsetY = 6;\n" +
                    "  ctx.fillStyle = goldGrad;\n" +
                    "  ctx.fillText(\"TABLA\", 256, 260);\n" +
                    "  const dataUrl = c.toDataURL(\"image/png\");\n" +
                    "  document.getElementById(\"appleIcon\").href = dataUrl;\n" +
                    "  document.getElementById(\"favIcon\").href = dataUrl;\n" +
                    "})();\n" +
                    "</script>\n" +
                    "<style>\n" +
                    "  * { box-sizing: border-box; -webkit-tap-highlight-color: transparent; user-select: none; }\n" +
                    "  body {\n" +
                    "    margin: 0; padding: 10px; background: #072E1B;\n" +
                    "    background-image: radial-gradient(circle at 50% 45%, rgba(22, 110, 64, 0.72) 0%, rgba(7, 46, 27, 0.96) 78%),\n" +
                    "      repeating-linear-gradient(45deg, rgba(255,255,255,0.015) 0px, rgba(255,255,255,0.015) 2px, transparent 2px, transparent 6px);\n" +
                    "    color: #FFFFFF; font-family: \"Trebuchet MS\", Arial, sans-serif;\n" +
                    "    display: flex; flex-direction: column; justify-content: space-between; min-height: 100dvh;\n" +
                    "  }\n" +
                    "  .header {\n" +
                    "    display: flex; justify-content: space-between; align-items: center;\n" +
                    "    background: rgba(3, 22, 13, 0.72); padding: 8px 12px; border-radius: 10px;\n" +
                    "    border: 1px solid rgba(255, 215, 110, 0.25); font-size: 13px;\n" +
                    "  }\n" +
                    "  .score-box { display: flex; flex-direction: column; gap: 2px; }\n" +
                    "  .score-title { font-size: 11px; color: #A5D6A7; text-transform: uppercase; letter-spacing: 0.6px; }\n" +
                    "  .score-val { font-size: 17px; font-weight: bold; color: #FFD54F; }\n" +
                    "  .pisonki { font-size: 11px; color: #80DEEA; }\n" +
                    "  .header-mid { display: flex; flex-direction: column; align-items: center; gap: 4px; }\n" +
                    "  .captured-info { font-size: 12px; color: #E8F5E9; }\n" +
                    "  .jazz-btn {\n" +
                    "    background: rgba(255, 255, 255, 0.12); color: #FFD54F;\n" +
                    "    border: 1px solid rgba(255, 213, 79, 0.4); border-radius: 6px; padding: 3px 9px;\n" +
                    "    font-size: 11px; font-weight: bold;\n" +
                    "  }\n" +
                    "  .opponent-zone { display: flex; flex-direction: column; align-items: center; gap: 5px; margin-top: 6px; }\n" +
                    "  .seat-label {\n" +
                    "    font-size: 12px; font-weight: bold; letter-spacing: 1px; text-transform: uppercase;\n" +
                    "    color: #C8E6C9; background: rgba(0, 0, 0, 0.35); padding: 2px 10px; border-radius: 999px;\n" +
                    "  }\n" +
                    "  .bot-cards { display: flex; gap: 6px; justify-content: center; min-height: 54px; }\n" +
                    "  .card-back {\n" +
                    "    width: 38px; height: 54px; border-radius: 6px;\n" +
                    "    background: radial-gradient(circle, rgba(255,213,79,0.28) 1px, transparent 1px), linear-gradient(135deg, #8E1515 0%, #5C0B0B 100%);\n" +
                    "    background-size: 8px 8px, 100% 100%; border: 2px solid #F5F5F5; box-shadow: 0 3px 7px rgba(0,0,0,0.5);\n" +
                    "  }\n" +
                    "  .status-bar {\n" +
                    "    text-align: center; font-size: 13px; font-weight: bold; color: #FFE082;\n" +
                    "    min-height: 20px; margin: 4px 0; text-shadow: 0 1px 2px rgba(0,0,0,0.7);\n" +
                    "  }\n" +
                    "  .table-felt {\n" +
                    "    flex: 1; display: flex; align-items: center; justify-content: space-between; gap: 10px;\n" +
                    "    padding: 10px 12px; background: rgba(4, 34, 20, 0.55); border-radius: 18px;\n" +
                    "    border: 2px solid rgba(255, 213, 79, 0.22); box-shadow: inset 0 0 25px rgba(0, 0, 0, 0.5);\n" +
                    "    margin: 4px 0; min-height: 155px;\n" +
                    "  }\n" +
                    "  .deck-pile { display: flex; flex-direction: column; align-items: center; justify-content: center; min-width: 66px; gap: 4px; }\n" +
                    "  .deck-stack { position: relative; width: 56px; height: 80px; }\n" +
                    "  .deck-layer {\n" +
                    "    position: absolute; inset: 0; border-radius: 7px;\n" +
                    "    background: linear-gradient(135deg, #991B1B, #5B0E0E); border: 2px solid #FFFFFF; box-shadow: 0 3px 8px rgba(0,0,0,0.55);\n" +
                    "  }\n" +
                    "  .deck-layer:nth-child(2) { transform: translate(3px, 3px); z-index: -1; }\n" +
                    "  .deck-count-badge { font-size: 11px; font-weight: bold; color: #FFD54F; background: rgba(0, 0, 0, 0.55); padding: 2px 7px; border-radius: 999px; }\n" +
                    "  .table-cards { flex: 1; display: flex; flex-wrap: wrap; align-content: center; justify-content: center; gap: 7px; }\n" +
                    "  .card {\n" +
                    "    width: 58px; height: 84px; background: #FFFDF9; border-radius: 8px;\n" +
                    "    display: flex; flex-direction: column; justify-content: space-between; padding: 5px 6px;\n" +
                    "    font-weight: bold; box-shadow: 0 4px 8px rgba(0, 0, 0, 0.5); border: 1.5px solid #D7CCC8;\n" +
                    "    transition: transform 0.12s, border-color 0.12s; cursor: pointer;\n" +
                    "  }\n" +
                    "  .card.red { color: #C62828; }\n" +
                    "  .card.black { color: #161616; }\n" +
                    "  .card.selected { transform: translateY(-10px); border: 3px solid #FFD54F; box-shadow: 0 7px 14px rgba(255, 213, 79, 0.65); }\n" +
                    "  .card-top { font-size: 14px; line-height: 1; text-align: left; }\n" +
                    "  .card-center { font-size: 23px; text-align: center; line-height: 1; }\n" +
                    "  .card-bot { font-size: 14px; line-height: 1; text-align: right; transform: rotate(180deg); }\n" +
                    "  .player-zone { display: flex; flex-direction: column; align-items: center; gap: 6px; margin-top: 6px; }\n" +
                    "  .actions { width: 100%; display: flex; gap: 8px; justify-content: center; }\n" +
                    "  .btn { flex: 1; max-width: 170px; height: 40px; border: none; border-radius: 8px; font-size: 13px; font-weight: bold; color: #FFFFFF; cursor: pointer; }\n" +
                    "  .btn-take { background: #00B248; }\n" +
                    "  .btn-take:disabled { background: #264D38; color: #81C784; opacity: 0.65; }\n" +
                    "  .btn-drop { background: #EF6C00; }\n" +
                    "  .btn-drop:disabled { background: #4E342E; color: #BCAAA4; opacity: 0.65; }\n" +
                    "  .player-cards { display: flex; justify-content: center; gap: 6px; flex-wrap: wrap; min-height: 88px; }\n" +
                    "  .overlay {\n" +
                    "    position: fixed; inset: 0; background: radial-gradient(circle at center, #114B2E 0%, #062415 100%);\n" +
                    "    display: flex; flex-direction: column; align-items: center; justify-content: center;\n" +
                    "    padding: 22px; z-index: 30; text-align: center;\n" +
                    "  }\n" +
                    "  .hidden { display: none; }\n" +
                    "  .overlay h1 { font-size: 48px; margin: 0 0 6px 0; color: #FFD54F; letter-spacing: 5px; text-shadow: 0 3px 10px rgba(0,0,0,0.6); }\n" +
                    "  .overlay p { font-size: 14px; color: #C8E6C9; margin: 4px 0 14px 0; }\n" +
                    "  .name-input {\n" +
                    "    width: 100%; max-width: 260px; height: 46px; border-radius: 10px;\n" +
                    "    border: 2px solid #FFD54F; background: rgba(0, 0, 0, 0.45); color: #FFFFFF;\n" +
                    "    font-size: 16px; text-align: center; outline: none; margin-bottom: 14px;\n" +
                    "  }\n" +
                    "  .name-input::placeholder { color: rgba(255, 255, 255, 0.55); }\n" +
                    "  .summary-box {\n" +
                    "    background: rgba(0,0,0,0.45); border: 1px solid rgba(255,213,79,0.3); border-radius: 12px;\n" +
                    "    padding: 14px 18px; margin: 12px 0; width: 100%; max-width: 340px; font-size: 14px; line-height: 1.6;\n" +
                    "  }\n" +
                    "  .btn-main { width: 230px; height: 52px; border: none; border-radius: 10px; background: #00C853; color: #FFFFFF; font-size: 17px; font-weight: bold; cursor: pointer; box-shadow: 0 4px 12px rgba(0,0,0,0.45); }\n" +
                    "</style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "  <div class=\"header\">\n" +
                    "    <div class=\"score-box\">\n" +
                    "      <span class=\"score-title\" id=\"hdrMyName\">ТИ</span>\n" +
                    "      <span class=\"score-val\" id=\"myTotal\">0</span>\n" +
                    "      <span class=\"pisonki\" id=\"myPisonki\">Пишoнки: 0</span>\n" +
                    "    </div>\n" +
                    "    <div class=\"header-mid\">\n" +
                    "      <div class=\"captured-info\" id=\"capturedCount\">Карти: 0 : 0</div>\n" +
                    "      <button class=\"jazz-btn\" id=\"btnJazz\">JAZZ: ON</button>\n" +
                    "    </div>\n" +
                    "    <div class=\"score-box\" style=\"text-align:right;\">\n" +
                    "      <span class=\"score-title\">БОТ</span>\n" +
                    "      <span class=\"score-val\" id=\"botTotal\">0</span>\n" +
                    "      <span class=\"pisonki\" id=\"botPisonki\">Пишoнки: 0</span>\n" +
                    "    </div>\n" +
                    "  </div>\n" +
                    "  <div class=\"opponent-zone\">\n" +
                    "    <div class=\"seat-label\">БОТ</div>\n" +
                    "    <div class=\"bot-cards\" id=\"botHand\"></div>\n" +
                    "  </div>\n" +
                    "  <div class=\"status-bar\" id=\"statusBar\">Твој ред! Избери карта од рака.</div>\n" +
                    "  <div class=\"table-felt\">\n" +
                    "    <div class=\"deck-pile\" id=\"deckVisual\">\n" +
                    "      <div class=\"deck-stack\"><div class=\"deck-layer\"></div><div class=\"deck-layer\"></div></div>\n" +
                    "      <div class=\"deck-count-badge\" id=\"deckBadge\">24</div>\n" +
                    "    </div>\n" +
                    "    <div class=\"table-cards\" id=\"tableCards\"></div>\n" +
                    "  </div>\n" +
                    "  <div class=\"player-zone\">\n" +
                    "    <div class=\"actions\">\n" +
                    "      <button class=\"btn btn-take\" id=\"btnTake\" disabled>СОБЕРИ</button>\n" +
                    "      <button class=\"btn btn-drop\" id=\"btnDrop\" disabled>ФРЛИ НА ТАБЛА</button>\n" +
                    "    </div>\n" +
                    "    <div class=\"player-cards\" id=\"myHand\"></div>\n" +
                    "    <div class=\"seat-label\" id=\"seatMyName\">ИГРАЧ</div>\n" +
                    "  </div>\n" +
                    "  <div class=\"overlay\" id=\"startOverlay\">\n" +
                    "    <h1>ТАБЛА</h1>\n" +
                    "    <p>1 на 1 против Бот • По 6 карти • Партија до 101</p>\n" +
                    "    <input class=\"name-input\" type=\"text\" id=\"playerNameInput\" maxlength=\"16\" placeholder=\"Enter your name\">\n" +
                    "    <button class=\"btn-main\" id=\"btnStart\">ЗАПОЧНИ</button>\n" +
                    "  </div>\n" +
                    "  <div class=\"overlay hidden\" id=\"roundOverlay\">\n" +
                    "    <h1 id=\"roundTitle\" style=\"font-size:32px;\">КРАЈ НА РАКА</h1>\n" +
                    "    <div class=\"summary-box\" id=\"roundSummary\"></div>\n" +
                    "    <button class=\"btn-main\" id=\"btnNextRound\">СЛЕДНА РАКА</button>\n" +
                    "  </div>\n" +
                    "<script>\n" +
                    "const SUITS = [{ sym: \"♠\", color: \"black\", id: \"S\" }, { sym: \"♣\", color: \"black\", id: \"C\" }, { sym: \"♥\", color: \"red\", id: \"H\" }, { sym: \"♦\", color: \"red\", id: \"D\" }];\n" +
                    "const RANKS = [\n" +
                    "  { label: \"A\", vals: [1, 11], points: 1 }, { label: \"2\", vals: [2], points: 0 }, { label: \"3\", vals: [3], points: 0 },\n" +
                    "  { label: \"4\", vals: [4], points: 0 }, { label: \"5\", vals: [5], points: 0 }, { label: \"6\", vals: [6], points: 0 },\n" +
                    "  { label: \"7\", vals: [7], points: 0 }, { label: \"8\", vals: [8], points: 0 }, { label: \"9\", vals: [9], points: 0 },\n" +
                    "  { label: \"10\", vals: [10], points: 1 }, { label: \"J\", vals: [12], points: 1 }, { label: \"Q\", vals: [13], points: 1 }, { label: \"K\", vals: [14], points: 1 }\n" +
                    "];\n" +
                    "const JAZZ_BARS = [\n" +
                    "  { bass: 87.31, chord: [174.61, 220.00, 261.63, 329.63] },\n" +
                    "  { bass: 73.42, chord: [146.83, 174.61, 220.00, 261.63] },\n" +
                    "  { bass: 98.00, chord: [196.00, 233.08, 293.66, 349.23] },\n" +
                    "  { bass: 65.41, chord: [130.81, 164.81, 196.00, 233.08] }\n" +
                    "];\n" +
                    "let playerName = \"ИГРАЧ\", deck = [], table = [], myHand = [], botHand = [], myCaptured = [], botCaptured = [];\n" +
                    "let myPisonki = 0, botPisonki = 0, myMatchScore = 0, botMatchScore = 0, lastCapturer = null;\n" +
                    "let selectedHandIdx = null, selectedTableIndices = new Set(), isPlayerTurn = true, jazzOn = true, jazzTimer = null, jazzStep = 0, audioCtx = null;\n" +
                    "function ensureAudio() {\n" +
                    "  const AC = window.AudioContext || window.webkitAudioContext;\n" +
                    "  if (!AC) return null;\n" +
                    "  if (!audioCtx) audioCtx = new AC();\n" +
                    "  if (audioCtx.state === \"suspended\") audioCtx.resume().catch(() => {});\n" +
                    "  return audioCtx;\n" +
                    "}\n" +
                    "function playFx(freq, duration = 0.07, type = \"triangle\", vol = 0.05) {\n" +
                    "  const ctxAudio = ensureAudio(); if (!ctxAudio) return;\n" +
                    "  try {\n" +
                    "    const now = ctxAudio.currentTime, osc = ctxAudio.createOscillator(), gain = ctxAudio.createGain();\n" +
                    "    osc.type = type; osc.frequency.setValueAtTime(freq, now);\n" +
                    "    gain.gain.setValueAtTime(vol, now); gain.gain.exponentialRampToValueAtTime(0.001, now + duration);\n" +
                    "    osc.connect(gain); gain.connect(ctxAudio.destination); osc.start(now); osc.stop(now + duration);\n" +
                    "  } catch (e) {}\n" +
                    "}\n" +
                    "function playJazzStep() {\n" +
                    "  if (!jazzOn) return;\n" +
                    "  const ctxAudio = ensureAudio(); if (!ctxAudio) return;\n" +
                    "  try {\n" +
                    "    const now = ctxAudio.currentTime, bar = JAZZ_BARS[Math.floor(jazzStep / 2) % JAZZ_BARS.length], isDownbeat = jazzStep % 2 === 0;\n" +
                    "    const bassOsc = ctxAudio.createOscillator(), bassGain = ctxAudio.createGain();\n" +
                    "    bassOsc.type = \"sine\"; bassOsc.frequency.setValueAtTime(isDownbeat ? bar.bass : bar.bass * 1.5, now);\n" +
                    "    bassGain.gain.setValueAtTime(0.055, now); bassGain.gain.exponentialRampToValueAtTime(0.001, now + 0.55);\n" +
                    "    bassOsc.connect(bassGain); bassGain.connect(ctxAudio.destination); bassOsc.start(now); bassOsc.stop(now + 0.56);\n" +
                    "    if (!isDownbeat) {\n" +
                    "      for (const noteFreq of bar.chord) {\n" +
                    "        const cOsc = ctxAudio.createOscillator(), cGain = ctxAudio.createGain();\n" +
                    "        cOsc.type = \"triangle\"; cOsc.frequency.setValueAtTime(noteFreq, now);\n" +
                    "        cGain.gain.setValueAtTime(0.016, now); cGain.gain.exponentialRampToValueAtTime(0.001, now + 0.65);\n" +
                    "        cOsc.connect(cGain); cGain.connect(ctxAudio.destination); cOsc.start(now); cOsc.stop(now + 0.66);\n" +
                    "      }\n" +
                    "    }\n" +
                    "    jazzStep++;\n" +
                    "  } catch (e) {}\n" +
                    "}\n" +
                    "function startJazzLoop() { if (jazzTimer) clearInterval(jazzTimer); jazzTimer = setInterval(playJazzStep, 620); }\n" +
                    "function buildDeck() {\n" +
                    "  const d = []; let uid = 0;\n" +
                    "  for (const s of SUITS) for (const r of RANKS) {\n" +
                    "    let pts = r.points; if (r.label === \"10\" && s.id === \"D\") pts = 2; if (r.label === \"2\" && s.id === \"C\") pts = 1;\n" +
                    "    d.push({ uid: uid++, label: r.label, vals: [...r.vals], points: pts, suit: s.sym, suitId: s.id, color: s.color });\n" +
                    "  }\n" +
                    "  for (let i = d.length - 1; i > 0; i--) { const j = Math.floor(Math.random() * (i + 1)); [d[i], d[j]] = [d[j], d[i]]; }\n" +
                    "  return d;\n" +
                    "}\n" +
                    "function canPartitionMatch(tableCards, handCard) {\n" +
                    "  if (tableCards.length === 0) return false;\n" +
                    "  function canPartitionWithTarget(cards, target) {\n" +
                    "    if (cards.length === 0) return true;\n" +
                    "    const first = cards[0], rest = cards.slice(1);\n" +
                    "    function findSubsets(idx, currentSum, chosenIndices) {\n" +
                    "      if (currentSum === target && canPartitionWithTarget(rest.filter((_, i) => !chosenIndices.includes(i)), target)) return true;\n" +
                    "      if (currentSum > target || idx >= rest.length) return false;\n" +
                    "      for (const v of rest[idx].vals) if (findSubsets(idx + 1, currentSum + v, [...chosenIndices, idx])) return true;\n" +
                    "      return findSubsets(idx + 1, currentSum, chosenIndices);\n" +
                    "    }\n" +
                    "    for (const v of first.vals) if (findSubsets(0, v, [])) return true;\n" +
                    "    return false;\n" +
                    "  }\n" +
                    "  for (const t of handCard.vals) if (canPartitionWithTarget(tableCards, t)) return true;\n" +
                    "  return false;\n" +
                    "}\n" +
                    "function getAllValidCaptures(handCard, tableList) {\n" +
                    "  const valid = [], n = tableList.length;\n" +
                    "  for (let mask = 1; mask < (1 << n); mask++) {\n" +
                    "    const subset = [], indices = [];\n" +
                    "    for (let i = 0; i < n; i++) if (mask & (1 << i)) { subset.push(tableList[i]); indices.push(i); }\n" +
                    "    if (canPartitionMatch(subset, handCard)) valid.push({ subset, indices });\n" +
                    "  }\n" +
                    "  return valid;\n" +
                    "}\n" +
                    "function applyNames() {\n" +
                    "  const raw = document.getElementById(\"playerNameInput\").value.trim();\n" +
                    "  playerName = raw ? raw.toUpperCase() : \"ИГРАЧ\";\n" +
                    "  document.getElementById(\"hdrMyName\").textContent = playerName;\n" +
                    "  document.getElementById(\"seatMyName\").textContent = playerName;\n" +
                    "}\n" +
                    "function startNewMatch() { applyNames(); ensureAudio(); startJazzLoop(); playJazzStep(); myMatchScore = 0; botMatchScore = 0; startNewRound(); }\n" +
                    "function startNewRound() {\n" +
                    "  deck = buildDeck(); table = []; myHand = []; botHand = []; myCaptured = []; botCaptured = [];\n" +
                    "  myPisonki = 0; botPisonki = 0; lastCapturer = null; selectedHandIdx = null; selectedTableIndices.clear(); isPlayerTurn = true;\n" +
                    "  for (let i = 0; i < 4; i++) table.push(deck.pop());\n" +
                    "  dealSixEach();\n" +
                    "  document.getElementById(\"startOverlay\").classList.add(\"hidden\");\n" +
                    "  document.getElementById(\"roundOverlay\").classList.add(\"hidden\");\n" +
                    "  setStatus(\"Твој ред, \" + playerName + \"! Избери карта од рака.\");\n" +
                    "  render();\n" +
                    "}\n" +
                    "function dealSixEach() {\n" +
                    "  for (let i = 0; i < 6 && deck.length > 0; i++) myHand.push(deck.pop());\n" +
                    "  for (let i = 0; i < 6 && deck.length > 0; i++) botHand.push(deck.pop());\n" +
                    "}\n" +
                    "function setStatus(msg) { document.getElementById(\"statusBar\").textContent = msg; }\n" +
                    "function createCardEl(card, isSelected, onClick) {\n" +
                    "  const el = document.createElement(\"div\");\n" +
                    "  el.className = \"card \" + card.color + (isSelected ? \" selected\" : \"\");\n" +
                    "  el.innerHTML = `<div class=\"card-top\">${card.label}${card.suit}</div><div class=\"card-center\">${card.suit}</div><div class=\"card-bot\">${card.label}${card.suit}</div>`;\n" +
                    "  if (onClick) el.addEventListener(\"click\", onClick);\n" +
                    "  return el;\n" +
                    "}\n" +
                    "function render() {\n" +
                    "  document.getElementById(\"myTotal\").textContent = myMatchScore;\n" +
                    "  document.getElementById(\"botTotal\").textContent = botMatchScore;\n" +
                    "  document.getElementById(\"myPisonki\").textContent = \"Пишoнки: \" + myPisonki;\n" +
                    "  document.getElementById(\"botPisonki\").textContent = \"Пишoнки: \" + botPisonki;\n" +
                    "  document.getElementById(\"capturedCount\").textContent = \"Карти: \" + myCaptured.length + \" : \" + botCaptured.length;\n" +
                    "  const deckVisual = document.getElementById(\"deckVisual\");\n" +
                    "  document.getElementById(\"deckBadge\").textContent = deck.length;\n" +
                    "  deckVisual.style.opacity = deck.length > 0 ? \"1\" : \"0.25\";\n" +
                    "  const botEl = document.getElementById(\"botHand\"); botEl.innerHTML = \"\";\n" +
                    "  for (let i = 0; i < botHand.length; i++) { const back = document.createElement(\"div\"); back.className = \"card-back\"; botEl.appendChild(back); }\n" +
                    "  const tableEl = document.getElementById(\"tableCards\"); tableEl.innerHTML = \"\";\n" +
                    "  table.forEach((card, idx) => {\n" +
                    "    tableEl.appendChild(createCardEl(card, selectedTableIndices.has(idx), () => {\n" +
                    "      if (!isPlayerTurn) return; playFx(390, 0.05);\n" +
                    "      if (selectedTableIndices.has(idx)) selectedTableIndices.delete(idx); else selectedTableIndices.add(idx);\n" +
                    "      render();\n" +
                    "    }));\n" +
                    "  });\n" +
                    "  const myEl = document.getElementById(\"myHand\"); myEl.innerHTML = \"\";\n" +
                    "  myHand.forEach((card, idx) => {\n" +
                    "    myEl.appendChild(createCardEl(card, selectedHandIdx === idx, () => {\n" +
                    "      if (!isPlayerTurn) return; playFx(450, 0.05);\n" +
                    "      selectedHandIdx = (selectedHandIdx === idx) ? null : idx;\n" +
                    "      render();\n" +
                    "    }));\n" +
                    "  });\n" +
                    "  const btnTake = document.getElementById(\"btnTake\"), btnDrop = document.getElementById(\"btnDrop\");\n" +
                    "  if (!isPlayerTurn || selectedHandIdx === null) { btnTake.disabled = true; btnDrop.disabled = true; }\n" +
                    "  else { btnDrop.disabled = false; btnTake.disabled = !canPartitionMatch(Array.from(selectedTableIndices).map(i => table[i]), myHand[selectedHandIdx]); }\n" +
                    "}\n" +
                    "document.getElementById(\"btnTake\").addEventListener(\"click\", () => {\n" +
                    "  if (!isPlayerTurn || selectedHandIdx === null) return;\n" +
                    "  const handCard = myHand[selectedHandIdx], indices = Array.from(selectedTableIndices).sort((a, b) => b - a), chosenTable = indices.map(i => table[i]);\n" +
                    "  if (!canPartitionMatch(chosenTable, handCard)) return;\n" +
                    "  playFx(640, 0.08); myHand.splice(selectedHandIdx, 1); for (const idx of indices) table.splice(idx, 1);\n" +
                    "  myCaptured.push(handCard, ...chosenTable); lastCapturer = \"player\";\n" +
                    "  let msg = \"Собра \" + (chosenTable.length + 1) + \" карти!\";\n" +
                    "  if (table.length === 0 && !(deck.length === 0 && myHand.length === 0 && botHand.length === 0)) { myPisonki++; msg = \"ПИШОНКА! (+1 поен)\"; playFx(840, 0.12); }\n" +
                    "  selectedHandIdx = null; selectedTableIndices.clear(); isPlayerTurn = false; setStatus(msg); render();\n" +
                    "  setTimeout(checkProgressOrBot, 650);\n" +
                    "});\n" +
                    "document.getElementById(\"btnDrop\").addEventListener(\"click\", () => {\n" +
                    "  if (!isPlayerTurn || selectedHandIdx === null) return;\n" +
                    "  playFx(260, 0.07); const handCard = myHand.splice(selectedHandIdx, 1)[0]; table.push(handCard);\n" +
                    "  selectedHandIdx = null; selectedTableIndices.clear(); isPlayerTurn = false; setStatus(\"Фрли \" + handCard.label + handCard.suit + \" на табла.\"); render();\n" +
                    "  setTimeout(checkProgressOrBot, 650);\n" +
                    "});\n" +
                    "function checkProgressOrBot() {\n" +
                    "  if (myHand.length === 0 && botHand.length === 0) {\n" +
                    "    if (deck.length > 0) { dealSixEach(); isPlayerTurn = true; setStatus(\"Нови по 6 карти! Твој ред, \" + playerName + \".\"); render(); } else finishRound();\n" +
                    "    return;\n" +
                    "  }\n" +
                    "  if (!isPlayerTurn) botMove();\n" +
                    "}\n" +
                    "function botMove() {\n" +
                    "  let bestMove = null, bestScore = -1;\n" +
                    "  for (let h = 0; h < botHand.length; h++) {\n" +
                    "    const card = botHand[h], captures = getAllValidCaptures(card, table);\n" +
                    "    for (const cap of captures) {\n" +
                    "      let s = cap.subset.length * 2 + card.points * 5;\n" +
                    "      for (const c of cap.subset) s += c.points * 5;\n" +
                    "      if (cap.subset.length === table.length) s += 20;\n" +
                    "      if (s > bestScore) { bestScore = s; bestMove = { handIdx: h, indices: cap.indices, subset: cap.subset }; }\n" +
                    "    }\n" +
                    "  }\n" +
                    "  if (bestMove) {\n" +
                    "    playFx(520, 0.08); const card = botHand.splice(bestMove.handIdx, 1)[0];\n" +
                    "    for (const idx of [...bestMove.indices].sort((a, b) => b - a)) table.splice(idx, 1);\n" +
                    "    botCaptured.push(card, ...bestMove.subset); lastCapturer = \"bot\";\n" +
                    "    if (table.length === 0 && !(deck.length === 0 && myHand.length === 0 && botHand.length === 0)) { botPisonki++; setStatus(\"Ботот направи ПИШОНКА со \" + card.label + card.suit + \"!\"); }\n" +
                    "    else setStatus(\"Ботот собра \" + (bestMove.subset.length + 1) + \" карти со \" + card.label + card.suit + \".\");\n" +
                    "  } else {\n" +
                    "    playFx(240, 0.07); let dropIdx = 0;\n" +
                    "    for (let i = 1; i < botHand.length; i++) if (botHand[i].points < botHand[dropIdx].points) dropIdx = i;\n" +
                    "    const dropped = botHand.splice(dropIdx, 1)[0]; table.push(dropped);\n" +
                    "    setStatus(\"Ботот фрли \" + dropped.label + dropped.suit + \". Твој ред!\");\n" +
                    "  }\n" +
                    "  render();\n" +
                    "  if (myHand.length === 0 && botHand.length === 0) {\n" +
                    "    setTimeout(() => { if (deck.length > 0) { dealSixEach(); isPlayerTurn = true; setStatus(\"Нови по 6 карти! Твој ред, \" + playerName + \".\"); render(); } else finishRound(); }, 700);\n" +
                    "  } else { isPlayerTurn = true; render(); }\n" +
                    "}\n" +
                    "function finishRound() {\n" +
                    "  if (table.length > 0) { if (lastCapturer === \"player\") myCaptured.push(...table); else if (lastCapturer === \"bot\") botCaptured.push(...table); table = []; }\n" +
                    "  const myCardPts = myCaptured.reduce((acc, c) => acc + c.points, 0), botCardPts = botCaptured.reduce((acc, c) => acc + c.points, 0);\n" +
                    "  const myCountBonus = myCaptured.length > botCaptured.length ? 3 : 0, botCountBonus = botCaptured.length > myCaptured.length ? 3 : 0;\n" +
                    "  const myRoundTotal = myCardPts + myCountBonus + myPisonki, botRoundTotal = botCardPts + botCountBonus + botPisonki;\n" +
                    "  myMatchScore += myRoundTotal; botMatchScore += botRoundTotal; render();\n" +
                    "  const isMatchOver = (myMatchScore >= 101 || botMatchScore >= 101) && myMatchScore !== botMatchScore;\n" +
                    "  const titleEl = document.getElementById(\"roundTitle\"), btnEl = document.getElementById(\"btnNextRound\");\n" +
                    "  if (isMatchOver) {\n" +
                    "    titleEl.textContent = myMatchScore > botMatchScore ? (\"ПОБЕДА НА \" + playerName + \"!\") : \"БОТОТ ПОБЕДИ!\";\n" +
                    "    btnEl.textContent = \"НОВА ПАРТИЈА\"; btnEl.onclick = startNewMatch;\n" +
                    "  } else { titleEl.textContent = \"КРАЈ НА РАКА\"; btnEl.textContent = \"СЛЕДНА РАКА\"; btnEl.onclick = startNewRound; }\n" +
                    "  document.getElementById(\"roundSummary\").innerHTML =\n" +
                    "    \"<strong>\" + playerName + \": +\" + myRoundTotal + \" поени</strong> (Вкупно: \" + myMatchScore + \")<br>\" +\n" +
                    "    \"Карти: \" + myCaptured.length + \" (\" + (myCountBonus > 0 ? \"+3\" : \"0\") + \") • Вредност: \" + myCardPts + \" • Пишoнки: \" + myPisonki + \"<br><br>\" +\n" +
                    "    \"<strong>БОТ: +\" + botRoundTotal + \" поени</strong> (Вкупно: \" + botMatchScore + \")<br>\" +\n" +
                    "    \"Карти: \" + botCaptured.length + \" (\" + (botCountBonus > 0 ? \"+3\" : \"0\") + \") • Вредност: \" + botCardPts + \" • Пишoнки: \" + botPisonki;\n" +
                    "  document.getElementById(\"roundOverlay\").classList.remove(\"hidden\");\n" +
                    "}\n" +
                    "document.getElementById(\"btnJazz\").addEventListener(\"click\", () => {\n" +
                    "  jazzOn = !jazzOn; document.getElementById(\"btnJazz\").textContent = jazzOn ? \"JAZZ: ON\" : \"JAZZ: OFF\";\n" +
                    "  if (jazzOn) { ensureAudio(); playJazzStep(); }\n" +
                    "});\n" +
                    "document.getElementById(\"btnStart\").addEventListener(\"click\", startNewMatch);\n" +
                    "</script>\n" +
                    "</body>\n" +
                    "</html>";

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webViewTabla = findViewById(R.id.webViewTabla);
        WebSettings settings = webViewTabla.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);

        webViewTabla.setWebViewClient(new WebViewClient());
        webViewTabla.setWebChromeClient(new WebChromeClient());

        webViewTabla.loadDataWithBaseURL(
                "https://tabla.local/",
                TABLA_HTML,
                "text/html",
                "UTF-8",
                null
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webViewTabla != null) {
            webViewTabla.onResume();
            webViewTabla.resumeTimers();
        }
    }

    @Override
    protected void onPause() {
        if (webViewTabla != null) {
            webViewTabla.onPause();
            webViewTabla.pauseTimers();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (webViewTabla != null) {
            webViewTabla.destroy();
            webViewTabla.removeAllViews();
        }
        super.onDestroy();
    }
}
