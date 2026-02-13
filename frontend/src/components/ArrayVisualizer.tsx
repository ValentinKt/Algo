import React from 'react';
import { motion, AnimatePresence } from 'framer-motion';

interface ArrayVisualizerProps {
  array: number[];
  comparingIndices?: number[];
  swappedIndices?: number[];
  currentIndex?: number;
  left?: number;
  right?: number;
  middle?: number;
}

const ArrayVisualizer: React.FC<ArrayVisualizerProps> = ({
  array,
  comparingIndices = [],
  swappedIndices = [],
  currentIndex,
  left,
  right,
  middle,
}) => {
  const maxValue = Math.max(...array, 1);

  return (
    <div className="flex items-end justify-center gap-1 h-64 p-4 bg-slate-900 rounded-lg overflow-hidden">
      <AnimatePresence>
        {array.map((value, index) => {
          const isComparing = comparingIndices.includes(index);
          const isSwapped = swappedIndices.includes(index);
          const isCurrent = currentIndex === index;
          const isInRange = (left !== undefined && right !== undefined) ? (index >= left && index <= right) : true;
          const isMiddle = middle === index;

          let color = 'bg-blue-500';
          if (isComparing) color = 'bg-yellow-400';
          if (isSwapped) color = 'bg-red-500';
          if (isCurrent) color = 'bg-green-500';
          if (isMiddle) color = 'bg-purple-500';
          if (!isInRange) color = 'bg-slate-700 opacity-30';

          return (
            <motion.div
              key={`${index}-${value}`}
              layout
              initial={{ opacity: 0, y: 20 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, scale: 0.5 }}
              className={`flex-1 min-w-[20px] ${color} rounded-t-sm relative group`}
              style={{ height: `${(value / maxValue) * 100}%` }}
            >
              <div className="absolute -top-8 left-1/2 -translate-x-1/2 opacity-0 group-hover:opacity-100 transition-opacity bg-slate-800 text-white text-xs px-2 py-1 rounded">
                {value}
              </div>
              {isMiddle && (
                <div className="absolute -top-6 left-1/2 -translate-x-1/2 text-purple-400 text-[10px] font-bold">
                  M
                </div>
              )}
            </motion.div>
          );
        })}
      </AnimatePresence>
    </div>
  );
};

export default ArrayVisualizer;
