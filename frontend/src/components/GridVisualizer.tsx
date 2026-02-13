import React from 'react';
import { motion } from 'framer-motion';

interface GridVisualizerProps {
  board: number[][];
  n: number;
  trying?: [number, number];
  placed?: [number, number];
  backtrack?: [number, number];
}

const GridVisualizer: React.FC<GridVisualizerProps> = ({
  board,
  n,
  trying,
  placed,
  backtrack,
}) => {
  return (
    <div 
      className="grid gap-2.5 p-8 bg-[#0B0F1A] rounded-2xl mx-auto border border-slate-800/50 shadow-[0_20px_50px_rgba(0,0,0,0.5)] relative overflow-hidden"
      style={{ 
        gridTemplateColumns: `repeat(${n}, minmax(0, 1fr))`,
        width: 'fit-content',
        maxWidth: '100%'
      }}
    >
      {/* Background Glow */}
      <div className="absolute inset-0 bg-gradient-to-br from-blue-500/5 to-purple-500/5 pointer-events-none" />

      {board.map((row, i) => (
        row.map((cell, j) => {
          const isTrying = trying?.[0] === i && trying?.[1] === j;
          const isJustPlaced = placed?.[0] === i && placed?.[1] === j;
          const isPlaced = cell === 1 || cell > 0;
          const isBacktrack = backtrack?.[0] === i && backtrack?.[1] === j;
          const isBlack = (i + j) % 2 === 1;

          let bgColor = isBlack ? 'bg-slate-900/80' : 'bg-slate-800/80';
          let borderColor = 'border-slate-700/50';
          let shadow = '';

          if (isTrying) {
            bgColor = 'bg-amber-500/10';
            borderColor = 'border-amber-400';
            shadow = 'shadow-[0_0_20px_rgba(251,191,36,0.3)]';
          }
          if (isJustPlaced) {
            bgColor = 'bg-emerald-500/10';
            borderColor = 'border-emerald-400';
            shadow = 'shadow-[0_0_20px_rgba(52,211,153,0.3)]';
          }
          if (isBacktrack) {
            bgColor = 'bg-rose-500/10';
            borderColor = 'border-rose-400';
            shadow = 'shadow-[0_0_20px_rgba(244,63,94,0.3)]';
          }

          return (
            <motion.div
              key={`${i}-${j}`}
              className={`w-14 h-14 flex items-center justify-center rounded-xl border-2 ${bgColor} ${borderColor} ${shadow} relative transition-all duration-300 backdrop-blur-sm group cursor-default`}
              initial={false}
              animate={{
                scale: isTrying || isBacktrack ? 1.08 : 1,
                y: isTrying ? -2 : 0,
                transition: { type: 'spring', stiffness: 400, damping: 20 }
              }}
            >
              {/* Cell Coordinates (only on hover) */}
              <div className="absolute top-1 left-1 text-[8px] font-bold text-slate-600 opacity-0 group-hover:opacity-100 transition-opacity">
                {i},{j}
              </div>

              {isPlaced && (
                <motion.div
                  initial={{ scale: 0, opacity: 0, rotate: -45, y: 10 }}
                  animate={{ scale: 1, opacity: 1, rotate: 0, y: 0 }}
                  className="flex items-center justify-center w-full h-full relative z-10"
                >
                  {cell === 1 && board.length <= 10 ? (
                    <span className="text-3xl drop-shadow-[0_0_12px_rgba(255,255,255,0.4)] filter brightness-110">👑</span>
                  ) : (
                    <span className={`text-xl font-black ${isJustPlaced ? 'text-emerald-400' : 'text-blue-400'} drop-shadow-[0_0_8px_rgba(96,165,250,0.3)] font-mono`}>
                      {cell}
                    </span>
                  )}
                </motion.div>
              )}
              
              {isTrying && (
                <motion.div
                  initial={{ opacity: 0 }}
                  animate={{ opacity: [0.1, 0.3, 0.1] }}
                  transition={{ repeat: Infinity, duration: 1.5 }}
                  className="absolute inset-0 bg-amber-400/5 rounded-xl"
                />
              )}

              {/* Backtrack indicator */}
              {isBacktrack && (
                <motion.div
                  initial={{ scale: 0.8, opacity: 0 }}
                  animate={{ scale: 1.2, opacity: 0 }}
                  transition={{ repeat: Infinity, duration: 0.8 }}
                  className="absolute inset-0 border-2 border-rose-500 rounded-xl"
                />
              )}
            </motion.div>
          );
        })
      ))}
    </div>
  );
};

export default GridVisualizer;
