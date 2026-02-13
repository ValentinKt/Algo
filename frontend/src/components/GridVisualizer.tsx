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
      className="grid gap-1 p-4 bg-slate-800 rounded-lg mx-auto"
      style={{ 
        gridTemplateColumns: `repeat(${n}, minmax(0, 1fr))`,
        width: 'fit-content',
        maxWidth: '100%'
      }}
    >
      {board.map((row, i) => (
        row.map((cell, j) => {
          const isTrying = trying?.[0] === i && trying?.[1] === j;
          const isJustPlaced = placed?.[0] === i && placed?.[1] === j;
          const isPlaced = cell === 1;
          const isBacktrack = backtrack?.[0] === i && backtrack?.[1] === j;
          const isBlack = (i + j) % 2 === 1;

          let bgColor = isBlack ? 'bg-slate-700' : 'bg-slate-600';
          if (isTrying) bgColor = 'bg-yellow-500';
          if (isJustPlaced) bgColor = 'bg-green-500';
          if (isBacktrack) bgColor = 'bg-red-500';

          return (
            <motion.div
              key={`${i}-${j}`}
              className={`w-12 h-12 flex items-center justify-center rounded-sm ${bgColor} relative`}
              initial={false}
              animate={{
                scale: isTrying || isBacktrack ? 1.1 : 1,
                transition: { type: 'spring', stiffness: 300, damping: 20 }
              }}
            >
              {isPlaced && (
                <motion.span
                  initial={{ scale: 0, opacity: 0 }}
                  animate={{ scale: 1, opacity: 1 }}
                  className="text-2xl"
                >
                  👑
                </motion.span>
              )}
              {isTrying && (
                <motion.span
                  initial={{ opacity: 0 }}
                  animate={{ opacity: [0, 1, 0] }}
                  transition={{ repeat: Infinity, duration: 1 }}
                  className="absolute inset-0 border-2 border-yellow-400 rounded-sm"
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
